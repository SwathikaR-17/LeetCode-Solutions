class Solution {
    public boolean searchMatrix(int[][] mat, int target) {
        int m = mat.length;
        int n = mat[0].length;
        int low = 0;
        int high = m*n - 1;
        while(low<=high) {
            int mid = low+(high-low)/2;
            //the basic idea is flattening the matrix into 1d array and then searching for target element using the formulas r and c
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