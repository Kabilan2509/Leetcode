class Solution {
    public int findCenter(int[][] edges) {
        boolean[] freq = new boolean[edges.length + 1];
        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];
            if(freq[u - 1]){
                return u;
            }
            if(freq[v - 1]){
                return v;
            }
            freq[u - 1] =  true;
            freq[v - 1] = true;
        }
        return 0;
    }
}