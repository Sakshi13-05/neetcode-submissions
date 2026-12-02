class Solution {
    public boolean isPalindrome(String s) {
        
        String str=s.toLowerCase().replaceAll("[^a-z0-9]", "");
        int left=0,right=str.length()-1;
        while(left<=right && str.charAt(left)==str.charAt(right)){
            left++;
            right--;
        }
        if(left>right) return true;

        return false;
    }
}
