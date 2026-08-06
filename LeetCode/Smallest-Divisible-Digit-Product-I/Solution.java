1class Solution {
2    public int smallestNumber(int n, int t) {
3        if(n%10==0) return n;
4        if(n<t) return t;
5        int k=n;
6        k=10-(k%10);
7        for(int i=n;i<=n+k;i++){
8            int prod=1;
9            int i1=i;
10            while(i1>0){
11                int r=i1%10;
12                prod*=r;
13                i1/=10;
14            }
15            if(prod%t==0){
16                return i;
17            }
18
19        }
20        return -1;
21        
22    }
23}