class Solution {
    public List<List<Integer>> l=new ArrayList<>();
    public List<Integer> t=new ArrayList<>();
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        demo(nums,0);
        

        return l;
        
    }
    public void demo(int[] nums,int i){
        if(i>=nums.length){
            if(l.contains(t)) return;
            l.add(new ArrayList<>(t));
            return;
        }
        t.add(nums[i]);
        demo(nums,i+1);
        t.remove(t.size()-1);
        demo(nums,i+1);
        return;
    }
}