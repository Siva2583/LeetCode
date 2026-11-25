class Solution {
    public int[] productExceptSelf(int[] nums) {
        int l=1,r=1,n=nums.length;
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=l;
            l*=nums[i];

        }for(int j=n-1;j>=0;j--){
            arr[j]*=r;
            r*=nums[j];
        }
        return arr;
        
        
    }
}