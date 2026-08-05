1class Solution {
2    public void path(int idx,int[] nums,List<List<Integer>> l,List<Integer> arr){
3        l.add(new ArrayList<>(arr));
4        for(int i=idx;i<nums.length;i++){
5            if(i!=idx && nums[i]==nums[i-1]){
6                continue;
7            }
8            arr.add(nums[i]);
9            path(i+1,nums,l,arr);
10            arr.remove(arr.size()-1);
11        }
12    }
13    public List<List<Integer>> subsetsWithDup(int[] nums) {
14        Arrays.sort(nums);
15        List<List<Integer>> l=new ArrayList<>();
16        path(0,nums,l,new ArrayList<>());
17        return l;
18
19        
20    }
21}