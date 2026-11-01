class Solution(object):
    def minMergedInteger(self, nums):
        l=float('inf')
        for i in range(0,len(nums),2):
            j=i+1
            s=str(str(nums[i])+str(nums[j]))
            l=min(l,int(s))

        return l
        