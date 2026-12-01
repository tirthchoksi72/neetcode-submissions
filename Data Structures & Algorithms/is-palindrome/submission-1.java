class Solution {
    public boolean isPalindrome(String s) {
        s = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        int i = 0;
        int j = s.length()-1;
        boolean result = true;
        while (i<j){
            if (s.charAt(i) == s.charAt(j)){
                i++;
                j--;
            }
            else{
                result = false;
                return result;
            }
        }
        return result;
    }
}