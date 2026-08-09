1class Solution {
2    public int search(int[] nums, int target) {
3        int res=-1;
4        int l=0,h=nums.length-1;
5        while(l<=h){
6            int mid=l+(h-l)/2;
7            if(nums[mid]==target){
8                res=mid;
9                break;
10            }
11            if(nums[l]<=nums[mid]){ 
12                if(nums[l]<=target && target<nums[mid]){
13                    h=mid-1;
14                }else{
15                    l=mid+1;
16                }
17            }
18            else{ 
19                if(nums[h]>=target && target>nums[mid]){
20                    l=mid+1;
21                }else{
22                    h=mid-1;
23                }
24            }
25            
26        }
27        return res;
28    }
29}