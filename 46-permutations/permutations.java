class Solution {
    private void generate(int[] arr, int ind, List<List<Integer>> result, List<Integer> curr, boolean[] visited)
    {
        if(ind >= arr.length){
            result.add(new ArrayList<>(curr));
            return;
        }
        for(int i = 0; i < arr.length; i++){
            if(visited[i]){
                continue;
            }
            curr.add(arr[i]);
            visited[i] = true;
            generate(arr,ind + 1, result,curr,visited);
            curr.remove(curr.size() - 1);
            visited[i] = false;
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        generate(nums,0,result,curr,new boolean[nums.length]);
        return result;
    }
}