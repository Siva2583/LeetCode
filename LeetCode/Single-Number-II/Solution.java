1class Solution(object):
2    def singleNumber(self, nums):
3        count=Counter(nums)
4        for i in range(len(nums)):
5            if(count[nums[i]]>1):
6                continue
7            return nums[i]
8        