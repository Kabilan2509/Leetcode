class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();
        int[] arr = new int[101];
        for(int i : bulbs){
            if(arr[i] == 0){
                arr[i]++;
            }
            else{
                arr[i]--;
            }
        }
        for(int i = 0; i < 101; i++){
            if(arr[i] == 1){
                ans.add(i);
            }
        }
        return ans;
    }
}