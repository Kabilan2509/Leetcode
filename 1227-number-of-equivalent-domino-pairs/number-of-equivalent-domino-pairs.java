class Solution {
    public int numEquivDominoPairs(int[][] dominoes) {
        int[] map = new int[100];
        int ans = 0;
        for(int[] num : dominoes){
            int key = Math.min(num[0],num[1]) * 10 + Math.max(num[0],num[1]);
            map[key]++;
        }
        for(int i : map){
            ans += i * (i - 1) / 2;
        }
        return ans;
    }
}