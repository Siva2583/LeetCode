1class Solution {
2
3    public void comb(int[] nums, List<List<Integer>> ans,List<Integer> temp, boolean[] used) {
4        if (temp.size() == nums.length) {
5            ans.add(new ArrayList<>(temp));
6            return;
7        }
8        for (int i = 0; i < nums.length; i++) {
9            if (used[i])
10                continue;
11            used[i] = true;
12            temp.add(nums[i]);
13            comb(nums, ans, temp, used);
14            temp.remove(temp.size() - 1);
15            used[i] = false;
16        }
17    }
18
19    public List<List<Integer>> permute(int[] nums) {
20        List<List<Integer>> ans = new ArrayList<>();
21        List<Integer> temp = new ArrayList<>();
22        boolean[] used = new boolean[nums.length];
23        comb(nums, ans, temp, used);
24        return ans;
25    }
26}