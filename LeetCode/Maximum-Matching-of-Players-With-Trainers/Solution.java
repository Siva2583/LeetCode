1class Solution {
2    public int matchPlayersAndTrainers(int[] g, int[] s) {
3        
4        int res=0;
5        Arrays.sort(g);
6        Arrays.sort(s);
7        int i=0,j=0,n=g.length,m=s.length;
8        while(i<n && j<m){
9            if(g[i]<=s[j]){
10                res+=1;
11                i++;
12            }
13            j++;
14        }
15        return res;
16        
17    }
18}