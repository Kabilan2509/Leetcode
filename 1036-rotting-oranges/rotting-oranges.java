class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        Queue<int[]> queue = new LinkedList<>();
        int[][] vis = new int[n][m];
        int freshOrange = 0;
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(grid[i][j] == 2){
                    queue.offer(new int[] {i, j});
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
        int[] dr = {-1,0,1,0};
        int[] dc = {0,1,0,-1};
        int ans = 0;
        while(!queue.isEmpty()){
            ans++;
            int size = queue.size();
            for(int i = 0; i < size; i++){
                int[] curr = queue.poll();
                int row = curr[0];
                int col = curr[1];
                for(int j = 0; j < 4; j++){
                    int nr = row + dr[j];
                    int nc = col + dc[j];
                    if(nr >= 0 && nr < n && nc >= 0 && nc < m && grid[nr][nc] == 1 && vis[nr][nc] == 0){
                        vis[nr][nc] = 1;
                        freshOrange--;
                        queue.offer(new int[] {nr,nc});
                    }
                }
            }
        }
        return freshOrange == 0 ? ans - 1 : -1;
    }
}