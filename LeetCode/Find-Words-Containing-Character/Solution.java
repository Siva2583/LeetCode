1class Solution {
2    public List<Integer> findWordsContaining(String[] w, char x) {
3        List<Integer> l=new ArrayList<>();
4        int i=0;
5        for(String s:w){
6            if(s.indexOf(x)!=-1){
7                l.add(i);
8            }
9            i++;
10        }
11        return l;
12        
13    }
14}