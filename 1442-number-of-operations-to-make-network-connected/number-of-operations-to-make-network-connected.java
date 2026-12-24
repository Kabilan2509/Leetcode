class Solution {
    private int findParent(int node, int[] parent){
        if(parent[node] == node) return node;
        return parent[node] = findParent(parent[node], parent);
    }
    private void union(int pu, int pv, int[] parent, int[] rank){
        if(rank[pu] < rank[pv]){
            parent[pu] = pv;
        }
        else if(rank[pv] < rank[pu]){
            parent[pv] = pu;
        }
        else{
            parent[pu] = pv;
            rank[pv]++;
        }
    }
    public int makeConnected(int n, int[][] connections) {
        if(connections.length < n - 1) return -1;
        int count = 0;
        int[] rank = new int[n];
        int[] parent = new int[n];
        for(int i = 0; i < n; i++) parent[i] = i;
        for(int[] edge : connections){
            int pu = findParent(edge[0],parent);
            int pv = findParent(edge[1],parent);
            if(pu != pv){
                union(pu,pv,parent,rank);
            }
        }
        for(int i = 0; i < n; i++){
            if(parent[i] == i){
                count++;
            }
        }
        return count - 1 <= connections.length ? count - 1 : -1;
    }
}