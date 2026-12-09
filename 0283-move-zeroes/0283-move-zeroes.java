class Solution {
    public void moveZeroes(int[] nums) {
        int k = 0; // k is used for finding non-zero element's index

        for(int i = 0; i < nums.length; i++){
            if(nums[i] != 0){
                // swap nums[i] & nums[k]
                int temp = nums[k];
                nums[k] = nums[i];
                nums[i] = temp;

                k ++;
            }
            // Else do not swap
        }
    }
}