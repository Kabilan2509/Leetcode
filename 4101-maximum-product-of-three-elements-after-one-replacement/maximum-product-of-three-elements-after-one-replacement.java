class Solution {
    public long maxProduct(int[] nums) {
        long lar = 0;
        long s_lar = 0;
        boolean flag= false;
        for(int j : nums){
            long i = (long) Math.abs(j);
            if(i > lar){
                s_lar = lar;
                lar = i;
            }
            else if(i > s_lar){
                s_lar = i;
            }
        }
        return (long) (lar * s_lar * 100000L);
    }
}