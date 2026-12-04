class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) return false;

        int n = matrix.length;
        int m = matrix[0].length;
        
        int l = 0, r = n - 1;
        while (l < r) {
            int mid = l + (r - l) / 2;
            if (matrix[mid][m - 1] < target) {
                l = mid + 1;
            } else {
                r = mid;
            }
        }
        
        int rowIdx = l;
        if (matrix[rowIdx][m - 1] < target) {
            return false;
        }

        l = 0; 
        r = m - 1;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (matrix[rowIdx][mid] == target) {
                return true;
            } else if (matrix[rowIdx][mid] < target) {
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }
        
        return false;
    }
}