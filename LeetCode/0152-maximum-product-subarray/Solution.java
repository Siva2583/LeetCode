class Solution {
    public int maxProduct(int[] nums) {
        int maxi=Integer.MIN_VALUE;
        int curr=1;
        int curr2=1;
        int n=nums.length;
        for(int i=0;i<nums.length;i++){
            if(curr==0) curr=1;
            if(curr2==0) curr2=1;
            curr*=nums[i];
            curr2*=nums[n-i-1];
            maxi=Math.max(maxi,Math.max(curr,curr2));


        }
        return maxi;
        
    }
}