class Solution(object):
    def searchRange(self, nums, target):
        if target not in nums:
            return [-1,-1]
        i,j=0,len(nums)-1
        f,l=False,False
        p,q=0,0
        while not(f and l):
            if not f:
                if(nums[i]==target):
                    p=i
                    f=True
                i+=1
            if not l:
                if(nums[j]==target):
                    q=j
                    l=True
                j-=1
        return[p,q]

        
        