class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        int ans = Integer.MAX_VALUE;
        int l = 0;
        int r = letters.length - 1;
        while(l <= r){
            if(letters[l] - 'a' <= target - 'a'){
                l++;
            }
            else if(letters[l] - 'a' > target - 'a'){
                ans = Math.min(ans,letters[l] - 'a');
                r--;
            }
        }
        // for(char c : letters){
        //     if((c - 'a') > (target - 'a')){
        //         ans = Math.min(ans, c - 'a');
        //     }
        // }
        return ans == Integer.MAX_VALUE ? letters[0] : (char) (ans + 'a');
    }
}