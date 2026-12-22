class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int count = 0;
        for(char c : s.toCharArray()){
            if(freq[c - 'a'] == 0){
                count++;
            }
            freq[c - 'a']++;
        }
        if(count <= k){
            return 0;
        }
        Arrays.sort(freq);
        int ans = 0;
        int t = 0;
        int i = 0;
        while(t < count - k && i < 26){
            if(freq[i] != 0){
                t++;
                ans += freq[i];
            }
            i++;
        }
        return ans;
    }
}