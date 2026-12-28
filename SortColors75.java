public class SortColors75 {
    //solution-1 Counting Sort t.c O(n) s.c O(1)
    // class Solution {
    // public void sortColors(int[] nums) {
    //     int count[] = new int [3];
    //     for(int i=0;i<nums.length;i++){
    //         count[nums[i]]++;
    //     }
    //     int j =0;
    //     for(int i=0;i<count.length;i++){
    //         while(count[i]>0){
    //             nums[j] = i;
    //             j++;
    //             count[i]--;
    //         }
    //     }
    // }
    //solution-2 Dutch National Flag Algorithm t.c O(n) s.c O(1)
    class Solution {
    public void sortColors(int[] nums) {
        int low = 0;
        int mid = 0;
        int high = nums.length-1;
        while(mid<=high){
            if(nums[mid]==0){
                int temp = nums[mid];
                nums[mid] = nums[low];
                nums[low] = temp;
                low++;
                mid++;
            }else if(nums[mid]==1){
                mid++;
            }else{
                int temp = nums[high];
                nums[high] = nums[mid];
                nums[mid] = temp;
                high--;
                
            }
        }
    }
 }
}

