class Solution {
    public int maxArea(int[] h) {
        int n = h.length;
        int l = 0;
        int r = h.length-1;
        int max = 0;
        while(l<r) {
            int cur = ((r-l)*Math.min(h[r], h[l]));
            if(max < cur) {
                max = cur;
            }
            else if(h[l]<h[r])
                l++;
            else
                r--;
        }
        return max;
    }
}