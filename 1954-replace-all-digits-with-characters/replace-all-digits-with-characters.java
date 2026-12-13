class Solution {
    public String replaceDigits(String s) {
        char[] ans = new char[s.length()];
        char[] st = s.toCharArray();
        ans[0] = st[0];
        for(int i = 1; i < s.length(); i++){
            if(st[i] - '0' >= 0 && st[i] - '0' <= 9){
                ans[i] = (char) (st[i - 1] + (st[i] - '0'));
            }
            else{
                ans[i] = st[i];
            }
        }
        return String.valueOf(ans);
    }
}