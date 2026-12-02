class Solution {
    public boolean isValid(int mid,int hr,int[] p){
        int n=p.length;
        for(int a:p){
            int r=(int)Math.ceil((double)a/mid);
            hr-=r;
        }
        if(hr>=0) return true;
        return false;
    }
    public int minEatingSpeed(int[] p, int hr) {
        int n=p.length;
        int l=1,h=Integer.MIN_VALUE;

        for(int a:p){
            //l=Math.min(a,l);
            h=Math.max(a,h);

        }
        int res=h;
        while(l<=h){
            int mid=l+(h-l)/2;
            if(isValid(mid,hr,p)){
                res=Math.min(res,mid);
                h=mid-1;
            }
            else{
                l=mid+1;
            }
        }return res;

        
    }
}