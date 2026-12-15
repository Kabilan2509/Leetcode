class Solution {
    public int countKConstraintSubstrings(String s, int k) {
        int ans = 0;
        int freq1 = 0;
        int freq0 = 0;
        int l = 0;
        for(int r = 0; r < s.length(); r++){
            if(s.charAt(r) == '0'){
                freq0++;
            }
            else{
                freq1++;
            }
            while(freq0 > k && freq1 > k){
                if(s.charAt(l) == '0'){
                    freq0--;
                }
                else{
                    freq1--;
                }
                l++;
            }
            ans += (r - l + 1);
        }
        return ans;
    }
}