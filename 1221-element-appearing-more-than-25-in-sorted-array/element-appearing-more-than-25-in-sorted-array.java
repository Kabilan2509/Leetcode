class Solution {
    public int findSpecialInteger(int[] arr) {
        int count = 0;
        int n = arr.length;
        for(int i = 0; i < n; i++){
            if(i - 1 >= 0 && arr[i - 1] == arr[i]){
                count++;
            }
            else{
                count = 1;
            }
            if(count > n / 4){
                return arr[i];
            }
        }
        return 0;
    }
}