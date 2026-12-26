class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();
        Set<Integer> set = new HashSet<>();
        for(int i : bulbs){
            if(!set.add(i)){
                set.remove(i);
            }
        }
        for(int i : set){
            ans.add(i);
        }
        Collections.sort(ans);
        return ans;
    }
}