class Solution {
    public int countElements(int[] nums) {
        int maxValue = Integer.MIN_VALUE;
        int minValue = Integer.MAX_VALUE;
        for(int i : nums){
            maxValue = Math.max(maxValue,i);
            minValue = Math.min(minValue,i);
        }
        int ans = 0;
        for(int i : nums){
            if(i != maxValue && i != minValue){
                ans++;
            }
        }
        return ans;
    }
}