class Solution {
    public static boolean[] isP=findy(10000000);
    public static boolean[] findy(int l){
        boolean[] b=new boolean[l+1];
        Arrays.fill(b,true);
        if(l>=0) b[0]=false;
        if(l>=1) b[1]=false;
        for(int i=2;(long)i*i<=l;i++){
            if(b[i]){
                for(long j=(long)i*i;j<=l;j+=i){
                    b[(int)j]=false;
                }
            }
        }return b;
    }
    public boolean validPair(int a,int b){
        int diff=Math.abs(a-b);
        return diff>=0 && diff<=10000000 && isP[diff];
    }
    public int longestGoodSubsequence(int[] nums) {
        int n=nums.length;
        if(n==0) return 0;
        int[] dp=new int[n];
        Arrays.fill(dp,1);
        int res=1;
        for(int i=1;i<n;i++){
            for(int j=0;j<i;j++){
                if(validPair(nums[j],nums[i]) && dp[j]+1>dp[i]){
                    dp[i]=dp[j]+1;
                }
            }
            if(dp[i]>res) res=dp[i];
        }
        return res;
    }
}