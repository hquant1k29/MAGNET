import os
from util.setting import log
from javalang.ast import Node
from anytree import AnyNode, RenderTree
from data.graph_builder.ast_builder import get_ast_edge, get_value_edge, get_ast_edge_without_value_edge
from data.graph_builder.cfg_builder import get_cfg_edge
# from data.graph_builder.fa_builder import get_if_edge, get_loops_edge
from data.graph_builder.fa_builder import get_if_edge, get_loops_edge, get_next_sib_edge, get_next_use_edge, get_next_token_edge
from data.graph_builder.dfg_builder import get_dfg_edge
from data.sast.java_2.ast_api import createtree
from data.graph_builder.code_graph import EDGE_DICT
from tqdm import tqdm
import time



# def build_graph(astdict,vocabdict, ast_edge, value_edge, cfg_edge, dfg_edge, if_augument, loops_augument):
#     graph_dict = {}
#     for path,tree in tqdm(astdict.items()):
#         nodelist = []
#         newtree=AnyNode(id=0,token=None,data=None, is_statement=False)
#         createtree(newtree, tree, nodelist)
#         x = []
#         edgesrc = []
#         edgetgt = []
#         edge_attr=[]

#         if ast_edge and value_edge:
#             get_ast_edge_without_value_edge(newtree, x, vocabdict, edgesrc, edgetgt, edge_attr)
#             get_value_edge(newtree, edgesrc, edgetgt, edge_attr)
#         elif ast_edge and not value_edge:
#             get_ast_edge(newtree, x, vocabdict, edgesrc, edgetgt, edge_attr)
#         else:
#             log.error("AST edge is compulsory!!!")
#             exit(-1)

#         # build cfg edge
#         if cfg_edge or dfg_edge:
#             get_cfg_edge(newtree, edgesrc, edgetgt, edge_attr)

#             if dfg_edge:
#                 newtree, edgesrc, edgetgt, edge_attr =  get_dfg_edge(newtree, edgesrc, edgetgt, edge_attr)

#             # delete unrequired edges
#             if not cfg_edge:
#                 edgesrc, edgetgt, edge_attr = delete_edge(edgesrc, edgetgt, edge_attr, [EDGE_DICT['cfg_edge']])

#             if not dfg_edge:
#                 edgesrc, edgetgt, edge_attr = delete_edge(edgesrc, edgetgt, edge_attr, [EDGE_DICT['dfg_edge']])

#         if  if_augument:
#             get_if_edge(newtree, edgesrc, edgetgt, edge_attr)

#         if loops_augument:
#             get_loops_edge(newtree, edgesrc, edgetgt, edge_attr)

#         edgesrc, edgetgt, edge_attr = remove_duplicates_edges(edgesrc, edgetgt, edge_attr)
        
#         edge_index=[edgesrc, edgetgt]
#         astlength=len(x)
#         file_name = os.path.splitext(os.path.basename(path))[0]
#         edge_attr = [inner[0] for inner in edge_attr]
#         graph_dict[file_name]=[[x,edge_index,edge_attr],astlength]
    
#     return graph_dict


def build_graph(astdict, vocabdict, ast_edge, cfg_edge, dfg_edge, enrich_ast, skip_length):
    graph_dict_ast = {}
    graph_dict_cfg = {}
    graph_dict_dfg = {}
    graph_dict_skip = []
    

    # "/home/zixian/PycharmProjects/Multigraph_match/data/data_source/dataset_bigclonebench/dataset_files/10005623.java"

    
    for path, tree in tqdm(astdict.items()):
        start_time = time.time()  # Start timer

        nodelist = []
        newtree = AnyNode(id=0, token=None, data=None, is_statement=False)
        createtree(newtree, tree, nodelist)
        x = []
        edgesrc = []
        edgetgt = []
        edge_attr = []


        get_ast_edge(newtree, x, vocabdict, edgesrc, edgetgt, edge_attr)

        ast_x = x
        ast_edge_index = [edgesrc, edgetgt]
        ast_edge_attr = edge_attr

        if skip_length and len(ast_x) <= skip_length:
        # build cfg edge
            if cfg_edge or dfg_edge:
                get_cfg_edge(newtree, edgesrc, edgetgt, edge_attr)
                
                if dfg_edge:
                    newtree, edgesrc, edgetgt, edge_attr = get_dfg_edge(newtree, edgesrc, edgetgt, edge_attr)

                # delete unrequired edges
                if not cfg_edge:
                    edgesrc, edgetgt, edge_attr = delete_edge(edgesrc, edgetgt, edge_attr, [EDGE_DICT['cfg_edge']])

                if not dfg_edge:
                    edgesrc, edgetgt, edge_attr = delete_edge(edgesrc, edgetgt, edge_attr, [EDGE_DICT['dfg_edge']])


            edgesrc, edgetgt, edge_attr = remove_duplicates_edges(edgesrc, edgetgt, edge_attr)


            cfg_x, new_cfg_edge, cfg_edge_attr, dfg_x, new_dfg_edge, dfg_edge_attr = split_cfg_dfg(x, edgesrc, edgetgt, edge_attr)


            file_name = os.path.splitext(os.path.basename(path))[0]

            if not enrich_ast:
                ast_edge_attr = [inner[0] for inner in ast_edge_attr]
                graph_dict_ast[file_name] = [[ast_x, ast_edge_index, ast_edge_attr], len(ast_x)]
            else:
                edge_index = [edgesrc, edgetgt]
                graph_dict_ast[file_name] = [[x, edge_index, edge_attr], len(x)]

            cfg_edge_attr = [inner[0] for inner in cfg_edge_attr]
            graph_dict_cfg[file_name] = [[cfg_x, new_cfg_edge, cfg_edge_attr], len(cfg_x)]


            dfg_edge_attr = [inner[0] for inner in dfg_edge_attr]
            graph_dict_dfg[file_name] = [[dfg_x, new_dfg_edge, dfg_edge_attr], len(dfg_x)]

        else:
            file_name = os.path.splitext(os.path.basename(path))[0]
            graph_dict_skip.append(file_name)



    return graph_dict_ast, graph_dict_cfg, graph_dict_dfg, graph_dict_skip






def split_cfg_dfg(x, edgesrc, edgetgt, edge_attr):
    cfg_edge = []
    cfg_edge_attr = []
    dfg_edge = []
    dfg_edge_attr = []

    for src, tgt, attr in zip(edgesrc, edgetgt, edge_attr):
        if attr[0] == EDGE_DICT['cfg_edge']:
            cfg_edge.append((src, tgt))
            cfg_edge_attr.append(attr)
        elif attr[0] == EDGE_DICT['dfg_edge']:
            dfg_edge.append((src, tgt))
            dfg_edge_attr.append(attr)

    cfg_nodes = set()
    dfg_nodes = set()


    for src, tgt in cfg_edge:
        cfg_nodes.add(src)
        cfg_nodes.add(tgt)
    for src, tgt in dfg_edge:
        dfg_nodes.add(src)
        dfg_nodes.add(tgt)

    
    cfg_x = [x[i] for i in cfg_nodes]
    dfg_x = [x[i] for i in dfg_nodes]
    
    cfg_index_map = {old_idx: new_idx for new_idx, old_idx in enumerate(sorted(cfg_nodes))}
    dfg_index_map = {old_idx: new_idx for new_idx, old_idx in enumerate(sorted(dfg_nodes))}

    new_cfg_edge_tuples = [(cfg_index_map[src], cfg_index_map[tgt]) for src, tgt in cfg_edge]
    new_dfg_edge_tuples = [(dfg_index_map[src], dfg_index_map[tgt]) for src, tgt in dfg_edge]

    new_cfg_edge = [[], []]
    for src, tgt in new_cfg_edge_tuples:
        new_cfg_edge[0].append(src)
        new_cfg_edge[1].append(tgt)
    
    new_dfg_edge = [[], []]
    for src, tgt in new_dfg_edge_tuples:
        new_dfg_edge[0].append(src)
        new_dfg_edge[1].append(tgt)


    if not cfg_x:
        cfg_x = [[0]]  # Add a dummy node
    if not dfg_x:
        dfg_x = [[0]]  # Add a dummy node
    

    if not new_cfg_edge[0]:
        new_cfg_edge = [[0], [0]]
    if not new_dfg_edge[0]:
        new_dfg_edge = [[0], [0]]
    
    if not cfg_edge_attr:
        cfg_edge_attr = [[0]]
    
    if not dfg_edge_attr:
        dfg_edge_attr = [[0]]
    
    return cfg_x, new_cfg_edge, cfg_edge_attr, dfg_x, new_dfg_edge, dfg_edge_attr







# def build_graph_visualization(astdict,vocabdict, ast_edge, value_edge, cfg_edge, dfg_edge, if_augument, loops_augument):
#     if len(astdict) != 1:
#         log.error("AST dictionary is not 1!!!")
#         exit(-1)
#     else:
#         path, tree =  next(iter(astdict.items()))
#         nodelist = []
#         newtree=AnyNode(id=0,token=None,data=None, is_statement=False)
#         createtree(newtree, tree, nodelist)
#         x = []
#         edgesrc = []
#         edgetgt = []
#         edge_attr=[]

#         if ast_edge and value_edge:
#             get_ast_edge_without_value_edge(newtree, x, vocabdict, edgesrc, edgetgt, edge_attr)
#             get_value_edge(newtree, edgesrc, edgetgt, edge_attr)
#         elif ast_edge and not value_edge:
#             get_ast_edge(newtree, x, vocabdict, edgesrc, edgetgt, edge_attr)
#         else:
#             log.error("AST edge is compulsory!!!")
#             exit(-1)

#         # build cfg edge
#         get_cfg_edge(newtree, edgesrc, edgetgt, edge_attr)

#         # build dfg edge
#         newtree, edgesrc, edgetgt, edge_attr =  get_dfg_edge(newtree, edgesrc, edgetgt, edge_attr)


#         # build if edge
#         get_if_edge(newtree, edgesrc, edgetgt, edge_attr)

#         # build loops edge
#         get_loops_edge(newtree, edgesrc, edgetgt, edge_attr)

#         # # delete unrequired edges
#         if not cfg_edge:
#             edgesrc, edgetgt, edge_attr = delete_edge(edgesrc, edgetgt, edge_attr, [EDGE_DICT['cfg_edge']])

#         if not dfg_edge:
#             edgesrc, edgetgt, edge_attr = delete_edge(edgesrc, edgetgt, edge_attr, [EDGE_DICT['dfg_edge']])

#         if not if_augument:
#             edgesrc, edgetgt, edge_attr = delete_edge(edgesrc, edgetgt, edge_attr, [EDGE_DICT['if_edge']])
#             edgesrc, edgetgt, edge_attr = delete_edge(edgesrc, edgetgt, edge_attr, [EDGE_DICT['ifelse_edge']])

#         if not loops_augument:
#             edgesrc, edgetgt, edge_attr = delete_edge(edgesrc, edgetgt, edge_attr, [EDGE_DICT['while_edge']])
#             edgesrc, edgetgt, edge_attr = delete_edge(edgesrc, edgetgt, edge_attr, [EDGE_DICT['for_edge']])

        
#         if if_augument and loops_augument:
#             get_next_sib_edge(newtree, edgesrc, edgetgt, edge_attr)
#             tokenlist=[]
#             get_next_token_edge(newtree, edgesrc, edgetgt, edge_attr, tokenlist)
#             variabledict={}
#             get_next_use_edge(newtree, edgesrc, edgetgt, edge_attr, variabledict)        

#         edgesrc, edgetgt, edge_attr = remove_duplicates_edges(edgesrc, edgetgt, edge_attr)

#     return newtree, edgesrc, edgetgt, edge_attr



# def build_graph_visualization(astdict,vocabdict, ast_edge, value_edge, cfg_edge, dfg_edge, if_augument, loops_augument):
#     if len(astdict) != 1:
#         log.error("AST dictionary is not 1!!!")
#         exit(-1)
#     else:
#         path, tree =  next(iter(astdict.items()))
#         nodelist = []
#         newtree=AnyNode(id=0,token=None,data=None, is_statement=False)
#         createtree(newtree, tree, nodelist)
#         x = []
#         edgesrc = []
#         edgetgt = []
#         edge_attr=[]
#         if ast_edge:
#             get_ast_edge(newtree, x, vocabdict, edgesrc, edgetgt, edge_attr)
#         else:
#             log.error("AST edge is compulsory!!!")
#             exit(-1)
        
#         if value_edge:
#             get_value_edge(newtree, edgesrc, edgetgt, edge_attr)
        
#         if cfg_edge:
#             get_cfg_edge(newtree, edgesrc, edgetgt, edge_attr)
        
#         if dfg_edge:
#            newtree, edgesrc, edgetgt, edge_attr =  get_dfg_edge(newtree, edgesrc, edgetgt, edge_attr)

#         if if_augument:
#             get_if_edge(newtree, edgesrc, edgetgt, edge_attr)
        
#         if loops_augument:
#             get_loops_edge(newtree, edgesrc, edgetgt, edge_attr)
    
#     return newtree, edgesrc, edgetgt, edge_attr

def delete_edge(edgesrc, edgetgt, edge_attr, edge_type):
    deleted_elements = [
        (src, tgt, attr)
        for src, tgt, attr in zip(edgesrc, edgetgt, edge_attr)
        if attr == edge_type
    ]
    filtered = [
        (src, tgt, attr)
        for src, tgt, attr in zip(edgesrc, edgetgt, edge_attr)
        if attr != edge_type
    ]

    # Convert the filtered results to lists
    edgesrc, edgetgt, edge_attr = (
        list(x) for x in zip(*filtered)
    ) if filtered else ([], [], [])

    return edgesrc, edgetgt, edge_attr


def remove_duplicates_edges(edgesrc, edgetgt, edge_attr):
    """
    Removes duplicate elements from the given edges based on (edgesrc, edgetgt, edge_attr) tuples.
    """
    seen = set()
    unique_edges = []
    for src, tgt, attr in zip(edgesrc, edgetgt, edge_attr):
        attr_value = attr[0][0]
        edge = (src, tgt, attr_value)
        if edge not in seen:
            unique_edges.append((src, tgt, attr))
            seen.add(edge)
    if unique_edges:
        edgesrc, edgetgt, edge_attr = zip(*unique_edges)
    else:
        edgesrc, edgetgt, edge_attr = [], [], []
    return list(edgesrc), list(edgetgt), list(edge_attr)