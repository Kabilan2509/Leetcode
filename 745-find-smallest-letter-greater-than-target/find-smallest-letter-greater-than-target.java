class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        int ans = Integer.MAX_VALUE;
        for(char c : letters){
            if((c - 'a') > (target - 'a')){
                ans = Math.min(ans, c - 'a');
            }
        }
        return ans == Integer.MAX_VALUE ? letters[0] : (char) (ans + 'a');
    }
}