class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<int[]> queue = new LinkedList<>();
        int n = grid.length;
        int m = grid[0].length;
        int freshOrange = 0;
        int[][] vis = new int[n][m];
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(grid[i][j] == 2){
                    queue.offer(new int[] {i,j});
                    vis[i][j] = 1;
                }
                else if(grid[i][j] == 1){
                    freshOrange++;
                }
            }
        }
        if(freshOrange == 0){
            return 0;
        }
        int ans = 0;
        int[] dr = {-1, 0, 1 ,0};
        int[] dc = {0, 1, 0 , -1};
        while(!queue.isEmpty()){
            ans++;
            int size = queue.size();
            for(int i = 0; i < size; i++){
                int[] curr = queue.poll();
                for(int j = 0; j < 4; j++){
                    int nr = curr[0] + dr[j];
                    int nc = curr[1] + dc[j];
                    if(nr >= 0 && nr < n && nc >= 0 && nc < m && grid[nr][nc] == 1 && vis[nr][nc] == 0){
                        vis[nr][nc] = 1;
                        freshOrange--;
                        queue.offer(new int[] {nr,nc});
                    }
                }
            }
        }
        System.out.println(ans);
        return freshOrange == 0 ?  ans - 1 : -1;
    }
}