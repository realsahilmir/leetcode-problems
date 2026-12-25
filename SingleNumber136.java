public class SingleNumber136 {
    //solution1 - Bit Manipulation T.C O(n) S.C O(1)
    class Solution {
    public int singleNumber(int[] nums) {
        int xr = 0;
        for(int num : nums){
            xr = xr ^ num;
        }
        return xr;
    }
}
}
