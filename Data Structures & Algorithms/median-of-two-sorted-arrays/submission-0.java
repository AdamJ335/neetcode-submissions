class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        // ensure nums1 is shortest array
        if (nums1.length > nums2.length) {
            int[] temp = nums1;
            nums1 = nums2;
            nums2 = temp;
        }

        int m = nums1.length;
        int n = nums2.length;
        int total = m+n;
        int half = (total+1) / 2;
        int low = 0;
        int high = m;


        while (low <= high) {
            int i = low + (high - low) / 2;
            int j = half - i; // returning left half elements

            // Read boundary elements around both partitions.
            // Use Integer.MIN_VALUE / Integer.MAX_VALUE when a cut sits
            // at an edge so comparisons still work uniformly.
            int maxLeft1 = (i > 0) ? nums1[i - 1] : Integer.MIN_VALUE;
            int minRight1 = (i < m) ? nums1[i] : Integer.MAX_VALUE;
            int maxLeft2 = (j > 0) ? nums2[j - 1] : Integer.MIN_VALUE;
            int minRight2 = (j < n) ? nums2[j] : Integer.MAX_VALUE;

            // check if combined left half is ordered
            if (maxLeft1 <= minRight2 && maxLeft2 <= minRight1) {
                int leftMax = Math.max(maxLeft1, maxLeft2);
                if (total % 2 == 1) {
                    return (double) leftMax;
                }
                int rightMin = Math.min(minRight1, minRight2);
                return (leftMax + rightMin) / 2.0;
            } else if (maxLeft1 > minRight2) {
                high = i - 1;
            } else {
                low = i + 1;
            }
        }
        // Throw exception for safety
        throw new IllegalArgumentException("Input arrays must be sorted in ascending order.");
        
    }
}
