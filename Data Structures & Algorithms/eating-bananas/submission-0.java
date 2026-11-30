class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int high = 1000000000; // max constraint
        int low = 1; // min constraint

        int ans = high;
        while (low <= high) {
            int mid = low + (high - low) /2;
            long hours = 0;
            for (int pile : piles) {
                // Ceiling division without floating-point precision issues
                hours += ((long) pile + mid - 1) / mid;
                if (hours > h) {
                    break; // already too slow, no need to go through
                }
            }
            if (hours <= h) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }

        }
        return ans;
    }
}
