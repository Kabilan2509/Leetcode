class Solution {
    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        int[][] dis = new int[n][n];
        for(int[] k : dis){
            Arrays.fill(k, (int) 1e8);
        }
        for(int i = 0; i < n; i++){
            dis[i][i] = 0;
        }
        for(int[] edge: edges){
            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];
            dis[u][v] = wt;
            dis[v][u] = wt;
        }
        for(int k = 0; k < n; k++){
            for(int i = 0; i < n; i++){
                for(int j = 0; j < n; j++){
                    if(dis[i][k] != (int) 1e8 && dis[k][j] != (int) 1e8){
                        dis[i][j] = Math.min(dis[i][j], dis[i][k] + dis[k][j]);
                    }
                }
            }
        }
        int count = Integer.MAX_VALUE;
        int ans = 0;
        for(int i = 0; i < n; i++){
            int c = 0;
            for(int j = 0; j < n; j++){
                if(dis[i][j] <= distanceThreshold){
                    c++;
                }
            }
            if(c <= count){
                count = c;
                ans = i;
            }
        }
        return ans;
    }
}