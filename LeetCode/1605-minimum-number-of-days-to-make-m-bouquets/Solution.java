class Solution {
    public boolean can(int[] b,int mid,int k,int m){
        int adj=0,cnt=0;
        for(int bd:b){
            if(bd<=mid){
                adj++;
                if(adj==k){
                    cnt++;
                    adj=0;
                    if(cnt>=m){
                        return true;
                    }
                }
            }else{
                adj=0;
            }

        }
        return false;
    }
    public int minDays(int[] b, int m, int k) {
        int n=b.length;
        if((long)m*k>n) return -1;
        int l=1,h=Integer.MIN_VALUE,res=-1;
        for(int a:b){
            h=Math.max(h,a);
        }
        while(l<=h){
            int mid=l+(h-l)/2;
            if(can(b,mid,k,m)){
                res=mid;
                h=mid-1;
            }
            else{
                l=mid+1;
            }
        }return res;

        
    }
}