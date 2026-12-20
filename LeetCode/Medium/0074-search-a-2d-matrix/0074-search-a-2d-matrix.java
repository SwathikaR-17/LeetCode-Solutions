class Solution {
    public boolean searchMatrix(int[][] mat, int target) {
        int m = mat.length;
        int n = mat[0].length;
        int low = 0;
        int high = m*n - 1;
        while(low<=high) {
            int mid = low+(high-low)/2;
            int r = mid/n;
            int c = mid%n;
            if(target==mat[r][c]) 
                return true;
            else if(target>mat[r][c]) 
                low = mid+1;
            else 
                high = mid-1;
        }
        return false;
    }
}