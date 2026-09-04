1class Solution {
2    public boolean isPowerOfFour(int n) {
3        if(n==1) return true;
4        if((n&1)==1) return false;
5        while(n>0){
6            if(n==1) return true;
7            else if((n&3)==0){ 
8                n>>=2;
9            }else{
10                return false;
11            }
12        }
13        return false;
14
15        
16    }
17}