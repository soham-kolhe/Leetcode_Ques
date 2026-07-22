class Solution {
    public void rotate(int[] nums, int k) {
        // int n = nums.length;
        // int[] ans = new int[n];

        // for(int i=0;i<n;i++){
        //     ans[(i+k) % n] = nums[i];
        // }

        // for(int i=0;i<n;i++){
        //     nums[i] = ans[i];
        // }
        
        int n = nums.length;
        k %= n;

        reverse(nums,0,n-1);
        reverse(nums,0,k-1);
        reverse(nums,k,n-1);
    }

    public void reverse(int[] arr,int start , int end){
        while(start<end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
}