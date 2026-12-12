class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int[] ans = new int[2];
        int le = 0;
        int r = numbers.length - 1;
        int csum = 0;
        while(le < r){
            csum += numbers[le];
            csum += numbers[r];
            if(csum == target){
                ans[0] = le + 1;
                ans[1] = r + 1;
                break;
            }
            else if(csum < target){
                csum -= numbers[le];
                csum -= numbers[r];
                le++;
            }
            else{
                csum -= numbers[le];
                csum -= numbers[r];
                r--;
            }
        }
        return ans;
    }
}