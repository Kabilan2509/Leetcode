class Solution {
    public static void csum(int[] arr,int ind,int target,List<Integer> list,List<List<Integer>> ans){
        if(ind==arr.length){
            if(target==0){
                ans.add(new ArrayList<>(list));
            }
            return;
        }
        if(arr[ind]<=target){
            list.add(arr[ind]);
            csum(arr,ind,target-arr[ind],list,ans);
            list.remove(list.size()-1);
        }
        csum(arr,ind+1,target,list,ans);
    }
    public List<List<Integer>> combinationSum(int[] arr, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        csum(arr,0,target,new ArrayList<Integer>(),ans);
        return ans;
    }
}