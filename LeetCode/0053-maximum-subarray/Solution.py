class Solution(object):
    def maxSubArray(self, nums):
        ms,cs=nums[0],nums[0]
        i=1
        while(i<len(nums)):
            cs=max(nums[i],cs+nums[i])
            ms=max(cs,ms)
            i+=1
        return ms        