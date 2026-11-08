class Solution(object):
    def countSuffix(self, nums, target):
        if(sorted(nums)!=sorted(target)):
            return 0
        n=len(nums)
        res=0
        while(res<n and nums[res]==target[res]):
            res+=1
        rev=n-1
        while(rev>0 and target[rev-1]>=target[rev]):
            rev-=1
        ans=0
        for i in range(n):
            if i<=res and i>=rev:
                ans+=1
            
        return ans
                
            
        
        
        