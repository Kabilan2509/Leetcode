class Solution {
    public int secondHighest(String s) {
        int[] freq = new int[10];
        int count = 0;
        int max = Integer.MIN_VALUE;
        for(char c : s.toCharArray()){
            int val = c - '0';
            if(val >= 0 && val <= 9 && freq[val] == 0){
                freq[val]++;
                max = Math.max(val,max);
                count++;
            }
        }
        if(count <= 1){
            return -1;
        }
        for(int i = max - 1; i >= 0; i--){
            if(freq[i] != 0){
                return i;
            }
        }
        return 0;
    }
}