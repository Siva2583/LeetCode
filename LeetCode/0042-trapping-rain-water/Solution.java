class Solution {
    public int trap(int[] h) {
        int l=0,r=h.length-1;
        int lmax=h[l],rmax=h[r];
        int w=0;
        while(l<r){
            if(lmax<rmax){
                l++;
                lmax=Math.max(h[l],lmax);
                w+=lmax-h[l];

            }
            else{
                r--;
                rmax=Math.max(h[r],rmax);
                w+=rmax-h[r];

            }
        }
        return w;
    }
}