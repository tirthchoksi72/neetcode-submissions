public class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq = new int[26];
        int maxfreq = 0;
        int l = 0;
        int res = 0;
        for (int r = 0; r<s.length(); r++){
            int index = s.charAt(r) - 'A';
            freq[index]++;
            maxfreq = Math.max(maxfreq, freq[index]);
            while ((r-l+1) - maxfreq > k){
                freq[s.charAt(l) - 'A']--;
                l++;
            }
            res = Math.max(res, r - l + 1);
        }
        return res;
    }
}
