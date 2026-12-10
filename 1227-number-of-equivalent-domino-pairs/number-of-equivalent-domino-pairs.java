class Solution {
    public int numEquivDominoPairs(int[][] dominoes) {
        Map<Integer,Integer> hmap = new HashMap<>();
        int ans = 0;
        for(int[] num : dominoes){
            int key = Math.min(num[0],num[1]) * 10 + Math.max(num[0],num[1]);
            if(!hmap.containsKey(key)){
                hmap.put(key,1);
            }
            else{
                int temp = hmap.get(key);
                ans += temp;
                hmap.put(key,temp + 1);
            }
        }
        return ans;
    }
}