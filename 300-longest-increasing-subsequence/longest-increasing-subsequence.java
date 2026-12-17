class Solution {
    private int find(int prev, int ind, int[] arr, int[][] dp){
        if(ind >= arr.length){
            return 0;
        }
        if(dp[ind][prev + 1] != -1){
            return dp[ind][prev + 1];
        }
        int pick = 0;
        if(prev == -1 || arr[ind] > arr[prev]){
            pick = 1 + find(ind, ind + 1, arr,dp);
        }
        int skip = find(prev, ind + 1, arr,dp);
        return dp[ind][prev + 1] = Math.max(pick,skip);
    }
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int[][] dp = new int[n][n];
        for(int[] k : dp){
            Arrays.fill(k, -1);
        }
        return find(-1,0,nums,dp);
    }
}