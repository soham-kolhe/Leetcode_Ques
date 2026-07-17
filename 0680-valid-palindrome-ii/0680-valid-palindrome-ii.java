class Solution {
    public boolean validPalindrome(String s) {
        int start = 0;
        int last = s.length()-1;

        while(start < last){
            if(s.charAt(start) == s.charAt(last)){
                start++;
                last--;
            } else {
                return Palindrome(s,start+1,last) || Palindrome(s,start,last-1);
            }
        }
        return true;
    }

    private boolean Palindrome(String s, int start, int last){
        while(start < last){
            if(s.charAt(start) != s.charAt(last)){
                return false;
            }
            start++;
            last--;
        }
        return true;
    }
}