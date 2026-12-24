public class MaxConsecutiveOnes485 {
    //solution1 - Running Count / Counter approach T.C O(n) S.C O(1)
    class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int largest = 0, count = 0;

        for (int num : nums) {
            count = (num == 1) ? count + 1 : 0;
            largest = Math.max(largest, count);
        }

        return largest;
    }
}
}
