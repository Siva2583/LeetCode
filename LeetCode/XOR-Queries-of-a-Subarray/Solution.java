1class Solution {
2    public int[] xorQueries(int[] arr, int[][] q) {
3        int n=arr.length;
4        int m=q.length;
5        int[] res=new int[m];
6        int[] pref=new int[n+1];
7        pref[0]=0;
8        for(int i=1;i<n+1;i++){
9            pref[i]=pref[i-1]^arr[i-1];
10        }
11        int k=0;
12        for(int[] row:q){
13            int l=row[0],r=row[1];
14            res[k++]=pref[r+1]^pref[l];
15
16        }
17        return res;
18        
19    }
20}