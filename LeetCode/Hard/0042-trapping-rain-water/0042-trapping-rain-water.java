class Solution {
    public int trap(int[] h) {
        int n = h.length;
        int lm[] = new int[n];
        lm[0] = h[0];
        for(int i=1;i<n;i++) {
            lm[i] = Math.max(lm[i-1], h[i]);
        }
        int rm[] = new int[n];
        rm[n-1] = h[n-1];
        for(int i=n-2;i>0;i--) {
            rm[i] = Math.max(rm[i+1], h[i]);
        }
        int ans=0;
        for(int i=1;i<n-1;i++) {
            ans = ans + (Math.min(lm[i], rm[i])-h[i]);
        }
        return ans;
    }
}