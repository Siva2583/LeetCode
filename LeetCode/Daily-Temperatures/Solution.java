1class Solution {
2    public int[] dailyTemperatures(int[] t) {
3        int n=t.length;
4        Stack<Integer> s=new Stack<>();
5        int[] res=new int[n];
6        for(int i=0;i<n;i++){
7            while(!(s.isEmpty()) && t[i]>t[s.peek()]){
8                int pre=s.pop();
9                res[pre]=i-pre;
10            }s.push(i);
11        }
12        return res;
13        
14    }
15}