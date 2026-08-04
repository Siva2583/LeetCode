1class Solution {
2    public static void recur(int csum,int[] cs,List<List<Integer>> l,List<Integer> t,int tar,int i){
3        if(csum==tar){
4            l.add(new ArrayList<>(t));
5            return;
6        }
7        if(csum>tar) return;
8        if(i==cs.length) return;
9        csum+=cs[i];
10        t.add(cs[i]);
11        recur(csum,cs,l,t,tar,i);
12        csum-=cs[i];
13        t.remove(t.size()-1);
14        recur(csum,cs,l,t,tar,i+1);
15    }
16    public List<List<Integer>> combinationSum(int[] cs, int tar) {
17        List<List<Integer>> l=new ArrayList<>();
18        List<Integer> t=new ArrayList<>();
19        recur(0,cs,l,t,tar,0);
20        return l;
21        
22    }
23}