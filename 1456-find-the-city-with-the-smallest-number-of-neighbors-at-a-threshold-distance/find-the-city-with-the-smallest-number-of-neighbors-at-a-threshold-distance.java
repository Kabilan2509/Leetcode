class Solution {
    private int[] spa(int n, int[][]edges, int src){
        int[] ans = new int[n];
        Arrays.fill(ans,(int) 1e8);
        ans[src] = 0;
        for(int i = 0; i < n - 1; i++){
            boolean updated = false;
            for(int[] edge : edges){
                int u = edge[0];
                int v = edge[1];
                int wt = edge[2];
                if(ans[u] != (int) 1e8 && ans[u] + wt < ans[v]){
                    ans[v] = ans[u] + wt;
                    updated = true;
                }
                if(ans[v] != (int) 1e8 && ans[v] + wt < ans[u]){
                    ans[u] = ans[v] + wt;
                    updated = true;
                }
            }
            if(!updated) break;
        }
        return ans;
    }
    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        int count = Integer.MAX_VALUE;
        int ans = 0;
        for(int i = 0; i < n; i++){
            int[] temp = spa(n,edges,i);
            int c = 0;
            for(int a : temp){
                if(a <= distanceThreshold) c++;
            }
            if(c <= count){
                ans = i;
                count = c;
            }
        }
        return ans;
    }
}