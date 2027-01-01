class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int l = 1;
        int r = 0;
        for (int p : piles) r = Math.max(r, p);  // largest pile

        while (l < r) {
            int mid = l + (r - l) / 2;           // avoids overflow
            if (hoursNeeded(piles, mid) <= h) {
                r = mid;        // mid works, so look for something smaller
            } else {
                l = mid + 1;    // mid is too slow, so go faster
            }
        }
        return l;               // smallest speed that works
    }

    private long hoursNeeded(int[] piles, int k) {
        long hours = 0;
        for (int p : piles) {
            hours += (p + k - 1) / k;   // ceiling division
        }
        return hours;
    }
}