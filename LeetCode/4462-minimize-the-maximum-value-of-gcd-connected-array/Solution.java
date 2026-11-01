class Solution {
    static long mini(long n){
        for(long i=2;i<=n/i;i++){
            if(n%i==0) return i;
        }
        return n;
        
    }
    public long minimumMaxValue(int n, int index, int value) {
        long l=index,r=(long) n-index-1;
        if(value==1 && (l>0 || r>0)) return -1;
        //long[] arr=new long[n];
        long p=mini(value);
        if(l>0){
            long sm;
            if(value%2==0) sm=value-2*l;
            else sm=value-p-2*(l-1);
            if(sm<=0) return -1;
        }
        long ans=value;
        if(r>0){
            if(value%2==0) ans=value+2*r;
            else ans=value+p+2*(r-1);
        }
        return ans;
        // arr[index]=value;
        // for(int i=index-1;i>=0;i--){
        //     long b=mini(arr[i+1]);
        //     arr[i]=arr[i+1]-b;
        //     if(arr[i]<=0) return -1;
        // }
        // for(int i=index+1;i<n;i++){
        //     long b=mini(arr[i-1]);
        //     arr[i]=arr[i-1]+b;
        // }
        // return arr[n-1];
    }
}