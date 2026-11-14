class Solution {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        int n = nums.size();
        int[] pref = new int[n + 1];
        for (int i = 0; i < n; i++) {
            pref[i + 1] = pref[i] + nums.get(i);
        }
        
        int res = Integer.MAX_VALUE;
        for (int len = l; len <= r; len++) {
            for (int end = len; end <= n; end++) {
                int currentSum = pref[end] - pref[end - len];
                if (currentSum > 0) {
                    res = Math.min(res, currentSum);
                }
            }
        }
        
        return res == Integer.MAX_VALUE ? -1 : res;
    }
}