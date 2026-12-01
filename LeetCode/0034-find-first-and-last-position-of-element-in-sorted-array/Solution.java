class Solution {
    public int[] searchRange(int[] nums, int target) {
        int f=-1;
        f=merger(nums,target,true);
        int l=-1;
        l=merger(nums,target,false);
        int[] arr=new int[]{f,l};
        return arr;
        
    }
    private int merger(int[] nums,int target,boolean b){
        int l=0;
        int h=nums.length-1;
        int count=-1;
        while(l<=h){
            int mid=(l+h)/2;
            if(nums[mid]==target){

                count=mid;
                if(b){
                    h=mid-1;
                }else{
                    l=mid+1;
                }
            }
            else if(target<nums[mid]){
                h=mid-1;
            }else{
                l=mid+1;
            }
        }
            return count;
        

    }
}