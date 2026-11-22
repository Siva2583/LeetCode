class Solution(object):
    def maxArea(self, h):
        n=len(h)
        l,r=0,n-1
        maxi=0
        while(l<r):
            le=min(h[l],h[r])
            br=r-l
            area=le*br
            maxi=max(maxi,area)
            if(h[l]<h[r]):
                l+=1
            else:
                r-=1
        return maxi

        """
        :type height: List[int]
        :rtype: int
        """
        