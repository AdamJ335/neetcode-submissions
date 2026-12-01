class Solution {
    public int findMin(int[] nums) {
        int low = 0;
        int high = nums.length-1;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] > nums[high]) { // pivot must be in right half
                low = mid + 1;
            } else { // right half has no pivot. ignore
                high = mid;
            }
        }
        return nums[low];
    }
}
