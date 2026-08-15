1class Solution {
2    public int singleNumber(int[] nums) {
3        int a=0,b=0;
4        for(int num:nums){
5            a=(a^num) & ~(b);
6            b=(b^num)& ~a;
7
8        }
9        return a;
10    }
11}