public class TrappingRainWater42 {
    //solution-1 Prefix + Suffix Maximum t.c O(n) s.c O(n)
    
// class Solution {
//     public int trap(int[] height) {

//         int leftMax[] = new int[height.length];
//         leftMax[0] = height[0];

//         for (int i = 1; i < height.length; i++) {
//             leftMax[i] = Math.max(height[i], leftMax[i - 1]);
//         }

//         int rightMax[] = new int[height.length];
//         rightMax[height.length - 1] = height[height.length - 1];

//         for (int i = height.length - 2; i >= 0; i--) {
//             rightMax[i] = Math.max(height[i], rightMax[i + 1]);
//         }

//         int trappedWater = 0;

//         for (int i = 0; i < height.length; i++) {
//             int waterLevel = Math.min(leftMax[i], rightMax[i]);
//             trappedWater += waterLevel - height[i];
//         }

//         return trappedWater;
//     }
      //solution-2 Two Pointer Approach t.c O(n) s.c O(1)
}


