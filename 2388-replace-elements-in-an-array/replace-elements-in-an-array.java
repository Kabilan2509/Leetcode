class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> hmap = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            hmap.put(nums[i] , i);
        }
        for(int i = 0; i < operations.length; i++){
            int o_value = operations[i][0];
            int index = hmap.get(o_value);
            int n_value = operations[i][1];
            nums[index] = n_value;
            hmap.put(n_value, index);
        }
        return nums;
    }
}