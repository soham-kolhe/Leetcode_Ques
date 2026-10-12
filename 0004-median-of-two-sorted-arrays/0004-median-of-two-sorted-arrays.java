class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n1 = nums1.length;
        int n2 = nums2.length;

        double ans = 0;
        int merged[] = new int[n1+n2];

        for(int i=0;i<n1+n2;i++){
            if(i < n1){
                merged[i] = nums1[i];
            } else {
                merged[i] = nums2[i-n1];
            }
        }

        Arrays.sort(merged);

        int total = n1+n2;
            
        if(total%2 != 0){
            ans = merged[total/2];
        } else {
            int middle1 = merged[total/2 - 1];
            int middle2 = merged[total/2];
            ans = (double)(middle1+middle2) / 2;
        }

        return ans;
    }
}