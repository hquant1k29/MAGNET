import json
import os
import time

import numpy as np
import torch
import torch.nn.functional as F
import torch.optim as optim
from sklearn.metrics import confusion_matrix, f1_score, precision_recall_curve, precision_score, recall_score
from torch import nn
from tqdm import tqdm, trange

from nets2.load_net import gnn_model
from util.setting import log


def transfer_label(label):
    return 1.0 if int(label) == 1 else -1.0


def _sample_to_device(sample, device):
    groups = []
    for name in ('ast', 'cfg', 'dfg'):
        groups.append([
            torch.as_tensor(getattr(sample, f'{name}_1'), dtype=torch.long, device=device),
            torch.as_tensor(getattr(sample, f'{name}_2'), dtype=torch.long, device=device),
            torch.as_tensor(getattr(sample, f'{name}_edge_index_1'), dtype=torch.long, device=device),
            torch.as_tensor(getattr(sample, f'{name}_edge_index_2'), dtype=torch.long, device=device),
            torch.as_tensor(getattr(sample, f'{name}_edge_attr_1'), dtype=torch.long, device=device),
            torch.as_tensor(getattr(sample, f'{name}_edge_attr_2'), dtype=torch.long, device=device),
        ])
    return groups


def _score(model, sample, device):
    embedding1, embedding2 = model(_sample_to_device(sample, device))
    return F.cosine_similarity(embedding1, embedding2).reshape(())


def _best_threshold(labels, scores, default=0.0):
    if len(set(labels)) < 2:
        return default
    precision, recall, thresholds = precision_recall_curve(labels, scores)
    if thresholds.size == 0:
        return default
    f1 = 2 * precision[:-1] * recall[:-1] / np.maximum(precision[:-1] + recall[:-1], 1e-12)
    return float(thresholds[int(np.nanargmax(f1))])


def evaluate_gmn(model, dataset, device, threshold=None, tune_threshold=False,
                 description='Validation', confusion_matrix_path=None):
    was_training = model.training
    model.eval()
    labels, scores, samples = [], [], []
    with torch.no_grad():
        for sample in tqdm(dataset, desc=description, total=len(dataset)):
            labels.append(int(sample.clone_label))
            scores.append(float(_score(model, sample, device).item()))
            samples.append(sample)

    threshold = _best_threshold(labels, scores, threshold or 0.0) if tune_threshold else float(threshold or 0.0)
    predictions = [int(score >= threshold) for score in scores]
    metrics = {
        'threshold': threshold,
        'precision': float(precision_score(labels, predictions, zero_division=0)),
        'recall': float(recall_score(labels, predictions, zero_division=0)),
        'f1': float(f1_score(labels, predictions, zero_division=0)),
        'samples': len(labels),
    }
    matrix = confusion_matrix(labels, predictions, labels=[0, 1])
    metrics['confusion_matrix'] = {
        'labels': ['Non-clone', 'Clone'],
        'tn': int(matrix[0, 0]),
        'fp': int(matrix[0, 1]),
        'fn': int(matrix[1, 0]),
        'tp': int(matrix[1, 1]),
    }
    if confusion_matrix_path:
        import matplotlib
        matplotlib.use('Agg')
        import matplotlib.pyplot as plt

        figure, axis = plt.subplots(figsize=(6, 5))
        image = axis.imshow(matrix, interpolation='nearest', cmap='Blues')
        figure.colorbar(image, ax=axis)
        axis.set(
            xticks=[0, 1], yticks=[0, 1],
            xticklabels=['Non-clone', 'Clone'],
            yticklabels=['Non-clone', 'Clone'],
            xlabel='Predicted label', ylabel='True label',
            title='Clone detection confusion matrix'
        )
        cutoff = matrix.max() / 2.0 if matrix.size else 0
        for row in range(2):
            for column in range(2):
                axis.text(column, row, str(matrix[row, column]), ha='center', va='center',
                          color='white' if matrix[row, column] > cutoff else 'black')
        figure.tight_layout()
        figure.savefig(confusion_matrix_path, dpi=160, bbox_inches='tight')
        plt.close(figure)
        metrics['confusion_matrix_path'] = confusion_matrix_path
    clone_types = sorted({sample.clone_type for sample in samples if sample.clone_type != 'Non_Clone'})
    metrics['recall_by_clone_type'] = {}
    for clone_type in clone_types:
        indexes = [i for i, sample in enumerate(samples) if sample.clone_type == clone_type]
        type_labels = [labels[i] for i in indexes]
        type_predictions = [predictions[i] for i in indexes]
        metrics['recall_by_clone_type'][clone_type] = float(
            recall_score(type_labels, type_predictions, zero_division=0)
        )
    log.info('%s metrics: %s', description, metrics)
    if was_training:
        model.train()
    return metrics


def _save_checkpoint(path, model, optimizer, scheduler, epoch, threshold, best_f1, net_params):
    torch.save({
        'epoch': epoch,
        'model_state_dict': model.state_dict(),
        'optimizer_state_dict': optimizer.state_dict(),
        'scheduler_state_dict': scheduler.state_dict(),
        'threshold': threshold,
        'best_f1': best_f1,
        'net_params': {k: v for k, v in net_params.items() if k != 'device'},
    }, path)


def train_gmn(MODEL_NAME, dataset, params, net_params, dirs):
    _, root_ckpt_dir, write_file_name, _ = dirs
    vocablen, trainset, valset, testset = (
        dataset.vocab_length, dataset.train_data, dataset.val_data, dataset.test_data
    )
    if not trainset or not valset or not testset:
        raise ValueError(
            f'Dataset split is empty: train={len(trainset)}, val={len(valset)}, test={len(testset)}'
        )

    device = net_params['device']
    net_params['vocablen'] = vocablen
    log.info('Vocab=%d, train=%d, val=%d, test=%d', vocablen, len(trainset), len(valset), len(testset))

    model = gnn_model(MODEL_NAME, net_params).to(device)
    optimizer = optim.Adam(
        model.parameters(), lr=params['init_lr'], weight_decay=params['weight_decay']
    )
    scheduler = optim.lr_scheduler.ReduceLROnPlateau(
        optimizer, mode='max', factor=params['lr_reduce_factor'],
        patience=params['lr_schedule_patience'], min_lr=params['min_lr']
    )
    criterion = nn.MSELoss()
    best_f1 = -1.0
    best_threshold = float(params.get('threshold', 0.0))
    history = []
    start_epoch = 0

    resume_path = params.get('resume_checkpoint')
    if resume_path:
        checkpoint = torch.load(resume_path, map_location=device)
        model.load_state_dict(checkpoint['model_state_dict'])
        optimizer.load_state_dict(checkpoint['optimizer_state_dict'])
        scheduler.load_state_dict(checkpoint['scheduler_state_dict'])
        start_epoch = int(checkpoint['epoch']) + 1
        best_threshold = float(checkpoint.get('threshold', best_threshold))
        best_f1 = float(checkpoint.get('best_f1', best_f1))
        previous_best_path = os.path.join(os.path.dirname(resume_path), 'best.pth')
        previous_best = (
            torch.load(previous_best_path, map_location=device)
            if os.path.exists(previous_best_path) else checkpoint
        )
        torch.save(previous_best, os.path.join(root_ckpt_dir, 'best.pth'))
        log.info('Resumed training from %s at epoch %d', resume_path, start_epoch)

    epochs = trange(start_epoch, params['epochs'], desc='Epoch')
    for epoch in epochs:
        model.train()
        epoch_start = time.time()
        indices = torch.randperm(len(trainset)).tolist()
        total_loss = 0.0

        for offset in tqdm(range(0, len(indices), params['batch_size']), desc='Batches'):
            batch_indices = indices[offset:offset + params['batch_size']]
            optimizer.zero_grad(set_to_none=True)
            losses = []
            for index in batch_indices:
                sample = trainset[index]
                target = torch.tensor(transfer_label(sample.clone_label), device=device)
                losses.append(criterion(_score(model, sample, device), target))
            batch_loss = torch.stack(losses).mean()
            batch_loss.backward()
            optimizer.step()
            total_loss += float(batch_loss.item()) * len(batch_indices)

        train_loss = total_loss / len(trainset)
        validation = evaluate_gmn(
            model, valset, device, threshold=best_threshold, tune_threshold=True,
            description=f'Validation epoch {epoch}'
        )
        scheduler.step(validation['f1'])
        row = {
            'epoch': epoch,
            'train_loss': train_loss,
            'learning_rate': optimizer.param_groups[0]['lr'],
            'seconds': time.time() - epoch_start,
            'validation': validation,
        }
        history.append(row)
        log.info('Epoch %d: loss=%.6f val_f1=%.6f lr=%g', epoch, train_loss,
                 validation['f1'], optimizer.param_groups[0]['lr'])

        if validation['f1'] > best_f1:
            best_f1 = validation['f1']
            best_threshold = validation['threshold']
            _save_checkpoint(os.path.join(root_ckpt_dir, 'best.pth'), model, optimizer,
                             scheduler, epoch, best_threshold, best_f1, net_params)
        if (epoch + 1) % params.get('save_epoch_interval', 1) == 0:
            _save_checkpoint(os.path.join(root_ckpt_dir, 'last.pth'), model, optimizer,
                             scheduler, epoch, best_threshold, best_f1, net_params)

        with open(write_file_name, 'w', encoding='utf-8') as result_file:
            json.dump({'history': history, 'best_validation_f1': best_f1,
                       'best_threshold': best_threshold}, result_file, indent=2)

    best_checkpoint = torch.load(os.path.join(root_ckpt_dir, 'best.pth'), map_location=device)
    model.load_state_dict(best_checkpoint['model_state_dict'])
    matrix_path = os.path.splitext(write_file_name)[0] + '_confusion_matrix.png'
    test_metrics = evaluate_gmn(
        model, testset, device, threshold=best_checkpoint['threshold'],
        description='Final test', confusion_matrix_path=matrix_path
    )
    result = {
        'history': history,
        'best_epoch': int(best_checkpoint['epoch']),
        'best_validation_f1': float(best_checkpoint['best_f1']),
        'best_threshold': float(best_checkpoint['threshold']),
        'test': test_metrics,
    }
    with open(write_file_name, 'w', encoding='utf-8') as result_file:
        json.dump(result, result_file, indent=2)
    return result
