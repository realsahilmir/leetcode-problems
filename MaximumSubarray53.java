public class MaximumSubarray53{
    //solution-1 Kadane's Algorithm T.C O(n) S.C O(1)
    class Solution {
    public int maxSubArray(int[] nums) {
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            currSum = currSum + nums[i];
            maxSum = Math.max(currSum , maxSum);
            if(currSum<0){
                currSum = 0;
            }
           
        }
        return maxSum;
    }
    //solution-2 Prefix Sum T.C O(n^2) S.C O(n) {time limit exceeded}
    // class Solution {
    // public int maxSubArray(int[] nums) {
    //     int currSum = 0;
    //     int maxSum = Integer.MIN_VALUE;
    //     int prefix[] = new int [nums.length];
    //     prefix[0] = nums[0];
    //     for(int i=1;i<nums.length;i++){
    //         prefix[i] = prefix[i-1]+nums[i];
    //     }
    //     for(int i=0;i<nums.length;i++){
    //         int start = i;
    //         for(int j=i;j<nums.length;j++){
    //             int end = j;
    //             currSum = start==0?prefix[end]:prefix[end]-prefix[start-1];
    //             if(maxSum<currSum){
    //                 maxSum=currSum;
    //             }
    //         }
    //     }
    //     return maxSum;
    // }
  }
}
