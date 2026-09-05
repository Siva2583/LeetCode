1class Solution(object):
2    def digitFrequencyScore(self, n):
3        s=str(n)
4        c=Counter(s)
5        res=0
6        for k,v in c.items():
7            res+=(int(k)*v)
8        return res
9        """
10        :type n: int
11        :rtype: int
12        """
13        