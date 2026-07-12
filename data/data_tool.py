from data.graph_builder.code_graph import Sample
from util.setting import log

def split_data(graph_dict: dict, labels: list):
    # split data into train, test, val

    train_data = []
    test_data = []
    val_data = []
    for ele in labels:
        file_name_1 = ele[0]
        file_name_2 = ele[1]
        label = int(ele[2])
        split_lable = int(ele[3])

        x1, edge1 = graph_dict[file_name_1]
        x2, edge2 = graph_dict[file_name_2]
        edge_index_1 = [edge1[0], edge1[1]]
        edge_attr_1 = edge1[2]
        edge_index_2 = [edge2[0], edge2[1]]
        edge_attr_2 = edge2[2]
        if split_lable == 0:
            train_data.append([[x1, x2, edge_index_1, edge_index_2, edge_attr_1, edge_attr_2], label])
        elif split_lable == 1:
            test_data.append([[x1, x2, edge_index_1, edge_index_2, edge_attr_1, edge_attr_2], label])
        elif split_lable == 2:
            val_data.append([[x1, x2, edge_index_1, edge_index_2, edge_attr_1, edge_attr_2], label])

    return train_data, test_data, val_data


def split_data_2(graph_dict_ast, graph_dict_cfg, graph_dict_dfg, labels: list, dataset_name: str, graph_dict_skip):
    train_data = []
    test_data = []
    val_data = []
    total_skip_length = 0

    for ele in labels:
        file_name_1 = ele[0]
        file_name_2 = ele[1]
        clone_label = int(ele[2])
        split_lable = int(ele[3])
        dataset_lable = int(ele[4])
        clone_type = str(ele[5])
        similarity_score = float(ele[6])
        if file_name_1 in graph_dict_skip or file_name_2 in graph_dict_skip:
            total_skip_length += 1
            continue
        else:

            if split_lable == 0:
                if dataset_name=='BigCloneBench' and dataset_lable==0:
                    ast1, ast_edge_index_1, ast_edge_attr_1 = graph_dict_ast[file_name_1][0]
                    ast2, ast_edge_index_2, ast_edge_attr_2 = graph_dict_ast[file_name_2][0]
                    cfg1, cfg_edge_index_1, cfg_edge_attr_1 = graph_dict_cfg[file_name_1][0]
                    cfg2, cfg_edge_index_2, cfg_edge_attr_2 = graph_dict_cfg[file_name_2][0]
                    dfg1, dfg_edge_index_1, dfg_edge_attr_1 = graph_dict_dfg[file_name_1][0]
                    dfg2, dfg_edge_index_2, dfg_edge_attr_2 = graph_dict_dfg[file_name_2][0]
                    train_data.append(Sample(ast1, ast2, ast_edge_index_1, ast_edge_index_2, ast_edge_attr_1, ast_edge_attr_2,
                                            cfg1, cfg2, cfg_edge_index_1, cfg_edge_index_2, cfg_edge_attr_1, cfg_edge_attr_2,
                                            dfg1, dfg2, dfg_edge_index_1, dfg_edge_index_2, dfg_edge_attr_1, dfg_edge_attr_2,
                                            clone_label, dataset_lable, clone_type, similarity_score))

                if dataset_name == 'GoogleCodeJam' and dataset_lable==1:
                    ast1, ast_edge_index_1, ast_edge_attr_1 = graph_dict_ast[file_name_1][0]
                    ast2, ast_edge_index_2, ast_edge_attr_2 = graph_dict_ast[file_name_2][0]
                    cfg1, cfg_edge_index_1, cfg_edge_attr_1 = graph_dict_cfg[file_name_1][0]
                    cfg2, cfg_edge_index_2, cfg_edge_attr_2 = graph_dict_cfg[file_name_2][0]
                    dfg1, dfg_edge_index_1, dfg_edge_attr_1 = graph_dict_dfg[file_name_1][0]
                    dfg2, dfg_edge_index_2, dfg_edge_attr_2 = graph_dict_dfg[file_name_2][0]
                    train_data.append(Sample(ast1, ast2, ast_edge_index_1, ast_edge_index_2, ast_edge_attr_1, ast_edge_attr_2,
                                            cfg1, cfg2, cfg_edge_index_1, cfg_edge_index_2, cfg_edge_attr_1, cfg_edge_attr_2,
                                            dfg1, dfg2, dfg_edge_index_1, dfg_edge_index_2, dfg_edge_attr_1, dfg_edge_attr_2,
                                            clone_label, dataset_lable, clone_type, similarity_score))
            elif split_lable == 1:
                if dataset_name=='BigCloneBench' and dataset_lable==0:
                    ast1, ast_edge_index_1, ast_edge_attr_1 = graph_dict_ast[file_name_1][0]
                    ast2, ast_edge_index_2, ast_edge_attr_2 = graph_dict_ast[file_name_2][0]
                    cfg1, cfg_edge_index_1, cfg_edge_attr_1 = graph_dict_cfg[file_name_1][0]
                    cfg2, cfg_edge_index_2, cfg_edge_attr_2 = graph_dict_cfg[file_name_2][0]
                    dfg1, dfg_edge_index_1, dfg_edge_attr_1 = graph_dict_dfg[file_name_1][0]
                    dfg2, dfg_edge_index_2, dfg_edge_attr_2 = graph_dict_dfg[file_name_2][0]
                    test_data.append(Sample(ast1, ast2, ast_edge_index_1, ast_edge_index_2, ast_edge_attr_1, ast_edge_attr_2,
                                                cfg1, cfg2, cfg_edge_index_1, cfg_edge_index_2, cfg_edge_attr_1, cfg_edge_attr_2,
                                                dfg1, dfg2, dfg_edge_index_1, dfg_edge_index_2, dfg_edge_attr_1, dfg_edge_attr_2,
                                                clone_label, dataset_lable, clone_type, similarity_score))
                if dataset_name == 'GoogleCodeJam' and dataset_lable==1:
                    ast1, ast_edge_index_1, ast_edge_attr_1 = graph_dict_ast[file_name_1][0]
                    ast2, ast_edge_index_2, ast_edge_attr_2 = graph_dict_ast[file_name_2][0]
                    cfg1, cfg_edge_index_1, cfg_edge_attr_1 = graph_dict_cfg[file_name_1][0]
                    cfg2, cfg_edge_index_2, cfg_edge_attr_2 = graph_dict_cfg[file_name_2][0]
                    dfg1, dfg_edge_index_1, dfg_edge_attr_1 = graph_dict_dfg[file_name_1][0]
                    dfg2, dfg_edge_index_2, dfg_edge_attr_2 = graph_dict_dfg[file_name_2][0]
                    test_data.append(Sample(ast1, ast2, ast_edge_index_1, ast_edge_index_2, ast_edge_attr_1, ast_edge_attr_2,
                                                cfg1, cfg2, cfg_edge_index_1, cfg_edge_index_2, cfg_edge_attr_1, cfg_edge_attr_2,
                                                dfg1, dfg2, dfg_edge_index_1, dfg_edge_index_2, dfg_edge_attr_1, dfg_edge_attr_2,
                                                clone_label, dataset_lable, clone_type, similarity_score))
            elif split_lable == 2:
                if dataset_name=='BigCloneBench' and dataset_lable==0:
                    ast1, ast_edge_index_1, ast_edge_attr_1 = graph_dict_ast[file_name_1][0]
                    ast2, ast_edge_index_2, ast_edge_attr_2 = graph_dict_ast[file_name_2][0]
                    cfg1, cfg_edge_index_1, cfg_edge_attr_1 = graph_dict_cfg[file_name_1][0]
                    cfg2, cfg_edge_index_2, cfg_edge_attr_2 = graph_dict_cfg[file_name_2][0]
                    dfg1, dfg_edge_index_1, dfg_edge_attr_1 = graph_dict_dfg[file_name_1][0]
                    dfg2, dfg_edge_index_2, dfg_edge_attr_2 = graph_dict_dfg[file_name_2][0]
                    val_data.append(Sample(ast1, ast2, ast_edge_index_1, ast_edge_index_2, ast_edge_attr_1, ast_edge_attr_2,
                                                cfg1, cfg2, cfg_edge_index_1, cfg_edge_index_2, cfg_edge_attr_1, cfg_edge_attr_2,
                                                dfg1, dfg2, dfg_edge_index_1, dfg_edge_index_2, dfg_edge_attr_1, dfg_edge_attr_2,
                                                clone_label, dataset_lable, clone_type, similarity_score))
                if dataset_name == 'GoogleCodeJam' and dataset_lable==1:
                    ast1, ast_edge_index_1, ast_edge_attr_1 = graph_dict_ast[file_name_1][0]
                    ast2, ast_edge_index_2, ast_edge_attr_2 = graph_dict_ast[file_name_2][0]
                    cfg1, cfg_edge_index_1, cfg_edge_attr_1 = graph_dict_cfg[file_name_1][0]
                    cfg2, cfg_edge_index_2, cfg_edge_attr_2 = graph_dict_cfg[file_name_2][0]
                    dfg1, dfg_edge_index_1, dfg_edge_attr_1 = graph_dict_dfg[file_name_1][0]
                    dfg2, dfg_edge_index_2, dfg_edge_attr_2 = graph_dict_dfg[file_name_2][0]
                    val_data.append(Sample(ast1, ast2, ast_edge_index_1, ast_edge_index_2, ast_edge_attr_1, ast_edge_attr_2,
                                                cfg1, cfg2, cfg_edge_index_1, cfg_edge_index_2, cfg_edge_attr_1, cfg_edge_attr_2,
                                                dfg1, dfg2, dfg_edge_index_1, dfg_edge_index_2, dfg_edge_attr_1, dfg_edge_attr_2,
                                                clone_label, dataset_lable, clone_type, similarity_score))

    log.info(f"Total skip length: {total_skip_length}")
    return train_data, test_data, val_data