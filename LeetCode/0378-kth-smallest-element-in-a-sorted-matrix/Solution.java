class Solution {
    public int kthSmallest(int[][] nums, int k) {
        int n=nums.length;
        int ka=0;
        int[] arr=new int[n*n];
        for(int i=0;i<n;i++){
            for (int j=0;j<n;j++){
                arr[ka++]=nums[i][j];
            }
        }
        Arrays.sort(arr);
        return arr[k-1];
        
    }
}