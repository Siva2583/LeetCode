class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int cur = nums[0], minCur = nums[0], ms = Math.abs(nums[0]);
        for (int i = 1; i < nums.length; i++) {
            cur = Math.max(nums[i], cur + nums[i]);
            minCur = Math.min(nums[i], minCur + nums[i]);
            ms = Math.max(ms, Math.max(cur, Math.abs(minCur)));
        }
        return ms;
    }
}