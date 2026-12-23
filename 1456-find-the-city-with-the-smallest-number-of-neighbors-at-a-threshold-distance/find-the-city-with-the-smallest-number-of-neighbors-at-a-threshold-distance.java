class Solution {
    private int[] spa(int n, List<List<int[]>> adj, int src, int distanceThreshold){
        int[] ans = new int[n];
        Arrays.fill(ans,(int) 1e8);
        ans[src] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> Integer.compare(a[1],b[1]));
        pq.offer(new int[]{src,0});
        while(!pq.isEmpty()){
            int[] curr = pq.poll();
            int node = curr[0];
            int dist = curr[1];
            if(dist > distanceThreshold) break;
            if(dist > ans[node]) continue;
            for(int[] edge : adj.get(node)){
                int nn = edge[0];
                int nd = edge[1];
                if(dist + nd < ans[nn]){
                    ans[nn] = dist + nd;
                    pq.offer(new int[]{nn, dist + nd});
                }
            }
        }
        return ans;
    }
    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        List<List<int[]>> adj = new ArrayList<>();
        for(int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }
        for(int[] edge : edges){
            adj.get(edge[0]).add(new int[] {edge[1],edge[2]});
            adj.get(edge[1]).add(new int[] {edge[0],edge[2]});
        }
        int count = Integer.MAX_VALUE;
        int ans = 0;
        for(int i = 0; i < n; i++){
            int[] temp = spa(n,adj,i, distanceThreshold);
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