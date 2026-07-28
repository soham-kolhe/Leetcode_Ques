class Solution {
    public void sortColors(int[] nums) {
        for(int i=0; i<nums.length-1; i++) {
            int temp = i;
            for(int j=i+1; j<nums.length; j++) {
                if(nums[temp] > nums[j]) {
                    temp = j;
                }
            }
            int tempValue = nums[i];
            nums[i] = nums[temp];
            nums[temp] = tempValue;
        }
    }
}