1class Solution {
2    public int scoreOfString(String s) {
3        int res=0;
4        for(int i=1;i<s.length();i++){
5            res+=(Math.abs((s.charAt(i)-'a')-(s.charAt(i-1)-'a')));
6        }
7        return res;
8        
9    }
10}