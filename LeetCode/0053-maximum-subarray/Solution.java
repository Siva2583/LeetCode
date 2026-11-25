class Solution {
    public int maxSubArray(int[] nums) {
        int n=nums.length,cs=nums[0],ms=nums[0],i=1;
        while(i<n){
            cs=Math.max(nums[i],cs+nums[i]);
            ms=Math.max(cs,ms);
            i++;
        }
        return ms;
    }
}