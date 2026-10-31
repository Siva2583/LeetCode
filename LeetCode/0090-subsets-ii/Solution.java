class Solution {
    public List<List<Integer>> l=new ArrayList<>();
    public List<Integer> t=new ArrayList<>();
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        demo(nums,0);
        //List<List<Integer>> ans = new ArrayList<>();

        
        return l;
        
    }
    public void demo(int[] nums,int i){
        l.add(new ArrayList<>(t));
        for(int j=i;j<nums.length;j++){
            if(j>i && nums[j]==nums[j-1]) continue;
            t.add(nums[j]);
            demo(nums,j+1);
            t.remove(t.size()-1);
            //demo(nums,j+1);
        }
        
        
    }
}