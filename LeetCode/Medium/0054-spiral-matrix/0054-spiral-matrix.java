class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> ans = new ArrayList<>();
        int top = 0;
        int bottom = matrix.length-1;
        int left = 0;
        int right = matrix[0].length-1;

        while(top<=bottom && left<=right) {
            //top one : left-right (loop condition)
            for(int j=left;j<=right;j++) {
                ans.add(matrix[top][j]);
            }
            top++; //ensure tht it wont be going into tht row again 
            
            //right : top-bottom
            for(int i=top;i<=bottom;i++) {
                ans.add(matrix[i][right]);
            }
            right--;
            //bottom : right-left
            if(top<=bottom) { //we check this so that once visited row will not be visited again
                for(int j=right;j>=left;j--) {
                    ans.add(matrix[bottom][j]);
                }
                bottom--;
            }
            //left : bottom-top 
            if(left<=right) {
                for(int i=bottom;i>=top;i--) {
                    ans.add(matrix[i][left]);
                }
                left++;
            }
        }
        return ans;
    }
}