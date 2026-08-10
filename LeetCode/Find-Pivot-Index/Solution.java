1class Solution {
2    public int pivotIndex(int[] nums) {
3        int n=nums.length;
4        int leftsum=0;
5        int total=0;
6        for(int num:nums){
7            total+=num;
8        }
9        for(int i=0;i<n;i++){
10
11            if(leftsum==total-leftsum-nums[i]){
12                return i;
13            }
14            leftsum+=nums[i];
15
16        }
17        return -1;
18        
19    }
20}