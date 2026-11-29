class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int l = 0;
        int r = rows * cols -1;
        // converts matrix to 1D array before binary search
        while (l <= r) {
            int mid = l + (r-l)/2;
            int cell = matrix[mid / cols][mid % cols];

            if (cell == target) {
                return true;
            } else if (cell < target) {
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }
        return false;
    }
}
