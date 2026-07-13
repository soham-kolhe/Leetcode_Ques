class Solution {
    public int strStr(String haystack, String needle) {
        if(needle.length() == 0) return -1;

        int h=0,n=0;
        int start = 0;

        while(h < haystack.length()){
            if(haystack.charAt(h) == needle.charAt(n)){
                h++;
                n++;
                if(n == needle.length()) return start;
            } else {
                start++;
                h=start;
                n=0;
            }
        }
        return -1;
    }
}