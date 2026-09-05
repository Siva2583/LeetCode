1class Solution {
2    public int minimumOperations(int[] nums) {
3        int cnt=0;
4        for(int num:nums){
5            if(num%3==0) continue;
6            cnt+=Math.min(3-num%3,num%3);
7        }return cnt;
8        
9    }
10}