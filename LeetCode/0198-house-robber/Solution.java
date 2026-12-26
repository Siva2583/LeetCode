class Solution {
    public int rob(int[] nums) {
        int a=0;
        int b=0;
        for(int num:nums){
            int c=Math.max(a,num+b);
            b=a;
            a=c;
        }
        return a;
    }
}