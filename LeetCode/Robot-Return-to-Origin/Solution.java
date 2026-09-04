1class Solution {
2    public boolean judgeCircle(String m) {
3        int x=0,y=0;
4        for(char c:m.toCharArray()){
5            if(c=='U') x++;
6            else if(c=='D') x--;
7            else if(c=='L') y--;
8            else y++;
9
10            
11        }
12        return x==0 && y==0;
13
14        
15    }
16}