import java.util.Arrays;
public class MissingNumber268 {
    //soltuion-1 Sorting + Linear Search t.c O(nlogn) s.c O(1)
  
//  class Solution {
//     public int missingNumber(int[] nums) {
//         Arrays.sort(nums);
//         for(int i=0;i<nums.length;i++){
//             if(nums[i]!=i){
//                 return i;
//             }
//         }
//         return nums.length;
//     }
}
    //soltuion-2 Mathematical Sum Formula t.c O(n) s.c O(1)
    class Solution {
    public int missingNumber(int[] nums) {
      int n = nums.length;
      int expSum = (n * (n + 1))/2;
      int actSum = 0;
      for( int num:nums){
        actSum += num;
      }
      return expSum - actSum;
    }
}

