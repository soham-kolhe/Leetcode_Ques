class Solution {
    public int[] rearrangeArray(int[] nums) {
        int pos[] = new int[nums.length/2];
        int neg[] = new int[nums.length/2];

        int n1=0;
        int n2=0;

        for(int num : nums){
            if(num > 0){
                pos[n1++] = num;
            } else{
                neg[n2++] = num;
            }
        }

        n1 = 0;
        n2 = 0;

        for(int i = 0; i<nums.length;i++){
            if(i%2 == 0){
                nums[i] = pos[n1++];
            } else {
                nums[i] = neg[n2++];
            }
        }

        return nums;
    }
}