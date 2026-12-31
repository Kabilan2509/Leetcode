class Solution {
    public int findCenter(int[][] edges) {
        int[] freq = new int[edges.length + 1];
        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];
            if(freq[u - 1] != 0){
                return u;
            }
            if(freq[v - 1] != 0){
                return v;
            }
            freq[u - 1]++;
            freq[v - 1]++;
        }
        return 0;
    }
}