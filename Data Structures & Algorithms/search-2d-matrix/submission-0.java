class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int top = 0;
        int bottom = matrix.length-1;
        while (top <= bottom) {
            int mid = top + Math.round((bottom-top)/2);
            int[] row = matrix[mid];
            if (target < row[0]) { // is target before this row?
                bottom = mid-1;
            } else if (target > row[row.length-1]) { // is target after this row?
                top = mid+1;
            } else { // target must be in row
                int t = 0;
                int b = row.length-1;
                while (t <= b) {
                    int m = t + Math.round((b-t)/2);
                    if (target == row[m]) {
                        return true;
                    } else if (target < row[m]) {// item before mid of row?
                        b = m-1;
                    } else if (target > row[m]) { // item after mid of row?
                        t = m+1;
                    }
                }
                return false;
            }
        }
        return false;
    }
}
