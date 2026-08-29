1class Solution {
2    public double myPow(double x, int n) {
3        if(n<0){
4            x=1.0/x;
5            n=-n;
6        }
7        return recur(x,n);
8        
9    }
10    public double recur(double x,int n){
11        if(n==0){
12            return 1.0;
13        }
14        if((n&1)==1){
15            return x*recur(x*x,n/2);
16        }
17        return recur(x*x,n/2);
18
19    }
20}