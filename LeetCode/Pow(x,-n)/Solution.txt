1class Solution {
2    public double powe(double x,int n){
3        if(n==0){
4            return 1;
5        }
6        if(n%2!=0){
7            return x*powe(x*x,n/2);
8
9        }
10        return powe(x*x,n>>=1);
11    }
12    public double myPow(double x, int n) {
13        if(n<0){
14            x=1.0/x;
15        }
16        n=-n;
17        return powe(x,n);
18        
19    }
20}