class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
        Set<Character> set = new HashSet<>();
        int[] freq = new int[26];
        boolean flag = false;
        int ans = 0;
        for(char c : allowed.toCharArray()){
            freq[c - 'a']++;
        }
        for(String s : words){
            flag = false;
            for(char c : s.toCharArray()){
                if(freq[c - 'a'] == 0){
                    flag = true;
                    break;
                }
            }
            if(!flag){
                ans++;
            }
        }
        return ans;
    }
}