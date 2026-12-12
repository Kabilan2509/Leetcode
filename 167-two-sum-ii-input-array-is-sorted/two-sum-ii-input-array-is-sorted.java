class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int[] ans = new int[2];
        int le = 0;
        int r = numbers.length - 1;
        int csum = 0;
        while(le < r){
            csum = numbers[le] + numbers[r];
            if(csum == target){
                return new int[]{le + 1, r + 1};
            }
            else if(csum < target){
                le++;
            }
            else{
                r--;
            }
        }
        return ans;
    }
}