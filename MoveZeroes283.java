public class MoveZeroes283 {
    //solution-1 two pointer approach t.c: O(n) s.c: O(1)
    class Solution {
    public void moveZeroes(int[] nums) {

        int slow = 0;

        for (int fast = 0; fast < nums.length; fast++) {

            if (nums[fast] != 0) {

                int temp = nums[slow];
                nums[slow] = nums[fast];
                nums[fast] = temp;

                slow++;
            }
        }
    }
}
}
