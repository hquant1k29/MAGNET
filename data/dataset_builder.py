

import torch
import torch.utils
import torch.utils.data
import os
import sys
from data.sast.java_depreaction.ast_api import create_ast
from util.setting import log
from data.graph_builder.ast_builder import ast_type_dict_generator, gen_ast_graph
from data.data_tool import split_data, split_data_2
from data.sast.java_2.ast_api import create_ast as create_ast_2
from data.sast.java_2.ast_api import createseparategraph
from data.graph_builder.graph_builder import build_graph
import time
import random
import hashlib
import json
import pickle
from collections import defaultdict


class Dataset:
    def __init__(self, dataset_params):
        self.train_data = []
        self.test_data = []
        self.val_data = []
        self.vocab_length = 0 


def _resolve_path(path, project_root):
    if not path:
        return None
    return path if os.path.isabs(path) else os.path.join(project_root, path)


def _cache_path(cache_dir, dataset, dataset_params, labels_path):
    signature_fields = {
        key: dataset_params.get(key) for key in (
            'ast_edge', 'cfg_edge', 'dfg_edge', 'enrich_ast', 'skip_length',
            'max_train_samples', 'max_val_samples', 'max_test_samples', 'sampling_seed'
        )
    }
    signature_fields.update({
        'dataset': dataset,
        'labels_size': os.path.getsize(labels_path),
        'cache_version': 1,
    })
    digest = hashlib.sha256(
        json.dumps(signature_fields, sort_keys=True).encode('utf-8')
    ).hexdigest()[:16]
    return os.path.join(cache_dir, f'{dataset}_{digest}.pkl')


def stratified_sample_objects(samples, target_size, seed):
    """Return an exactly balanced, clone-type-stratified Sample subset."""
    if target_size is None:
        return samples
    if len(samples) < target_size:
        raise ValueError(f"Only {len(samples)} usable train samples remain; requested {target_size}")
    groups = defaultdict(list)
    for sample in samples:
        groups[(int(sample.clone_label), sample.clone_type)].append(sample)
    labels = sorted({key[0] for key in groups})
    label_quotas = {label: target_size // len(labels) for label in labels}
    for label in labels[:target_size % len(labels)]:
        label_quotas[label] += 1

    rng = random.Random(seed)
    selected = []
    for label in labels:
        keys = [key for key in groups if key[0] == label]
        total = sum(len(groups[key]) for key in keys)
        if total < label_quotas[label]:
            raise ValueError(f"Not enough usable samples for label {label}: {total}")
        exact = {key: label_quotas[label] * len(groups[key]) / total for key in keys}
        quotas = {key: int(exact[key]) for key in keys}
        remaining = label_quotas[label] - sum(quotas.values())
        order = sorted(keys, key=lambda key: (exact[key] - quotas[key], key), reverse=True)
        for key in order[:remaining]:
            quotas[key] += 1
        for key in sorted(keys):
            selected.extend(rng.sample(groups[key], quotas[key]))
    rng.shuffle(selected)
    return selected




class SemanticCodeGraphJavaDataset(Dataset):
    def __init__(self, dataset_params):
        super().__init__(dataset_params)
        dataset = dataset_params['name']
        project_root = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
        default_data_dir = os.path.join(os.path.abspath(os.path.dirname(__file__)), 'data_source', 'dataset_java')
        files_path = (
            dataset_params.get('data_dir')
            or os.environ.get('MAGNET_DATA_DIR')
            or default_data_dir
        )
        files_path = os.path.abspath(files_path)
        labels_path = os.path.join(files_path, 'clone_labels.txt')
        dataset_files_path = os.path.join(files_path, 'dataset_files')
        cache_dir = _resolve_path(
            dataset_params.get('cache_dir') or os.environ.get('MAGNET_CACHE_DIR') or 'cache',
            project_root
        )
        visualization = dataset_params['visualization']
        self.ast_edge = dataset_params['ast_edge']
        self.cfg_edge = dataset_params['cfg_edge']
        self.dfg_edge = dataset_params['dfg_edge']
        self.enrich_ast = dataset_params['enrich_ast']
        self.skip_length = dataset_params['skip_length']
        target_train_size = dataset_params.get('max_train_samples')
        target_val_size = dataset_params.get('max_val_samples')
        target_test_size = dataset_params.get('max_test_samples')
        sampling_seed = dataset_params.get('sampling_seed', 41)
        # Parse a modest reserve because skip_length may remove some pairs.
        candidate_train_size = int(target_train_size * 1.2) if target_train_size else None
        candidate_val_size = int(target_val_size * 1.2) if target_val_size else None
        candidate_test_size = int(target_test_size * 1.2) if target_test_size else None

        if not os.path.isfile(labels_path) or not os.path.isdir(dataset_files_path):
            raise FileNotFoundError(
                f"Dataset must contain clone_labels.txt and dataset_files/: {files_path}"
            )
        os.makedirs(cache_dir, exist_ok=True)
        cache_path = _cache_path(cache_dir, dataset, dataset_params, labels_path)
        if os.path.exists(cache_path) and not dataset_params.get('rebuild_cache', False):
            log.info(f"Loading processed dataset cache: {cache_path}")
            with open(cache_path, 'rb') as cache_file:
                cached = pickle.load(cache_file)
            self.train_data = cached['train_data']
            self.val_data = cached['val_data']
            self.test_data = cached['test_data']
            self.vocab_length = cached['vocab_length']
            log.info(f"Cached split sizes: train={len(self.train_data)}, val={len(self.val_data)}, test={len(self.test_data)}")
            return

        log.info("Creating AST...")
        astdict, vocabsize, vocabdict, filtered_labels = create_ast_2(
            dataset_files_path, labels_path, dataset,
            max_train_samples=candidate_train_size,
            max_val_samples=candidate_val_size,
            max_test_samples=candidate_test_size,
            sampling_seed=sampling_seed
        )
        
        log.info("Creating separate graph...")

        graph_dict_ast, graph_dict_cfg, graph_dict_dfg, graph_dict_skip = build_graph(astdict, vocabdict, self.ast_edge, self.cfg_edge, self.dfg_edge, self.enrich_ast, self.skip_length)



        log.info("Splitting data...")
        if not os.path.exists(labels_path):
            log.error(f"labels not found!! in {labels_path}")
            exit(-1)
        else:
            self.train_data, self.test_data, self.val_data = split_data_2(graph_dict_ast, graph_dict_cfg, graph_dict_dfg, filtered_labels, dataset, graph_dict_skip)
            self.train_data = stratified_sample_objects(
                self.train_data, target_train_size, sampling_seed
            )
            self.val_data = stratified_sample_objects(
                self.val_data, target_val_size, sampling_seed + 2
            )
            self.test_data = stratified_sample_objects(
                self.test_data, target_test_size, sampling_seed + 1
            )

        log.info("Dataset loaded successfully")
        log.info(f"Final split sizes: train={len(self.train_data)}, val={len(self.val_data)}, test={len(self.test_data)}")
        self.vocab_length = vocabsize
        cache_payload = {
            'train_data': self.train_data,
            'val_data': self.val_data,
            'test_data': self.test_data,
            'vocab_length': self.vocab_length,
        }
        temporary_cache = cache_path + '.tmp'
        log.info(f"Saving processed dataset cache: {cache_path}")
        with open(temporary_cache, 'wb') as cache_file:
            pickle.dump(cache_payload, cache_file, protocol=pickle.HIGHEST_PROTOCOL)
        os.replace(temporary_cache, cache_path)
