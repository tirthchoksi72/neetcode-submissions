class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int[] window = new int[26];
        int[] main = new int[26];
        int k = s1.length();
        for (int i = 0; i< k; i++){
            int index = s1.charAt(i) - 'a';
            main[index]++;
        }
        int l = 0;
        for (int r = 0; r<s2.length(); r++){   
            int index = s2.charAt(r) - 'a';
            window[index]++;
            if (r - l + 1 >= k){
                if (Arrays.equals(window, main)){
                    return true;
                }
                window[s2.charAt(l)-'a']--;
                l++;
            }
        }
        return false;
    }
}
