class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        int ans = 0;
        int l = 0;
        int r = letters.length - 1;
        while(l <= r){
            if(letters[l] - 'a' <= target - 'a'){
                l++;
            }
            else if(letters[l] - 'a' > target - 'a'){
                ans = l;
                r--;
            }
        }
        return ans == Integer.MAX_VALUE ? letters[0] : letters[ans];
    }
}