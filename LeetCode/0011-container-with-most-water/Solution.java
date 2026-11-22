class Solution {
    public int maxArea(int[] h) {
        int l=0;
        int r=h.length-1;
        int maxarea=Integer.MIN_VALUE;
        while(l<r){
            int le= Math.min(h[l],h[r]);
            int br=r-l;
            int area=le*br;
            maxarea=(maxarea<area)?area:maxarea;
            if(h[l]<h[r]){
                l++;
            }else{
                r--;
            }
        }
        return maxarea;
        
    }
}