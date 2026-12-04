class Solution {
    public boolean can(int[] nums,int mid,int k){
        int curr=1,cursum=0;
        for(int num:nums){
            cursum+=num;
            if(cursum>mid){
                curr++;
                cursum=num;
                
            }
        }return curr<=k;
    }
    public int splitArray(int[] nums, int k) {
        int n=nums.length;
        int l=0,h=0;
        for(int num:nums){
            l=Math.max(l,num);
            h+=num;
        }
        int res=l;
        while(l<=h){
            int mid=l+(h-l)/2;
            if(can(nums,mid,k)){
                res=mid;
                h=mid-1;

            }else{
                l=mid+1;
            }
        }return res;
        
    }
}