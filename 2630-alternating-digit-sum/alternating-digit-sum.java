class Solution {
    public int alternateDigitSum(int n) {
        int ans = 0;
        String num = String.valueOf(n);
        char[] digits = num.toCharArray();
        for(int i = 0; i < digits.length; i++){
            if(i % 2 == 0){
                ans += (digits[i] - '0');
            }
            else{
                ans -= (digits[i] - '0');
            }
        }
        return ans;
    }
}