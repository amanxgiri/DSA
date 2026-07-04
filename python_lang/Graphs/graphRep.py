from typing import Dict, List

def create_adj_list(n : int, edges: List[List[int]]) -> Dict[int, List[int]]:

    adj = {}
    
    for edge in edges:
        u = edge[0]
        v = edge[1]
        
        if adj.get(u,-1) == -1:
            adj[u] = []
            
        adj[u].append(v)
    
    return adj
        
def print_adj_list(adjList: Dict[int, List[int]]):
    
    for key, value in adjList.items():
        print(f"{key} -> {value}")
   

def main():
    n  = 5
    edges = [
    [0, 1],
    [0, 2],
    [1, 3],
    [2, 4],
    [3, 4]
] 

    adj = create_adj_list(n,edges)
    print_adj_list(adj)
    

if __name__ == "__main__":
    main()