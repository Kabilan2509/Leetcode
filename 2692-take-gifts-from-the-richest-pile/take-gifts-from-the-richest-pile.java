class Solution {
    public long pickGifts(int[] gifts, int k) {
        long ans = 0;
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for(int i : gifts){
            maxHeap.offer(i);
        }
        for(int i = 0; i < k; i++){
            int value = maxHeap.poll();
            int root = (int) Math.sqrt(value);
            maxHeap.offer(root);
        }
        for(int i : maxHeap){
            ans += i;
        }
        return ans;
    }
}