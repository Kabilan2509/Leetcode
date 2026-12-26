class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();
        for(int i : bulbs){
            if(ans.contains(i)){
                ans.remove(Integer.valueOf(i));
            }
            else{
                ans.add(i);
            }
        }
        Collections.sort(ans);
        return ans;
    }
}