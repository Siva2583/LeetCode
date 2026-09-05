1class Solution {
2    public int firstStableIndex(int[] nums, int k) {
3        int n=nums.length;
4        int[] mini=new int[n];
5        int[] maxi=new int[n];
6        int curmax=nums[0];
7        for(int i=0;i<n;i++){
8            maxi[i]=Math.max(curmax,nums[i]);
9            curmax=maxi[i];
10        }
11        int curmin=nums[n-1];
12        for(int i=n-1;i>=0;i--){
13            mini[i]=Math.min(curmin,nums[i]);
14            curmin=mini[i];
15        }
16        for(int i=0;i<n;i++){
17            if(maxi[i]-mini[i]<=k) return i;
18        }
19        return -1;
20
21        
22    }
23}