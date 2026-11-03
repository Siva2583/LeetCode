class Solution {
    public List<List<Integer>> combinationSum2(int[] c, int tar) {
        List<List<Integer>> l=new ArrayList<>();
        List<Integer> temp=new ArrayList<>();
        Arrays.sort(c);
        recur(l,temp,c,c.length,tar,0,0);
        return l;
        
    }
    public void recur(List<List<Integer>> l,List<Integer> temp,int[] c,int n,int tar,int curr,int idx){
        if(tar==curr){
            // if(l.contains(temp)){
            //     return;
            // }
            l.add(new ArrayList<>(temp));
            return;
        }
        if(idx>=n || curr>tar) return;
        // if(c[idx]>tar-curr){
        //     recur(l,temp,c,n,tar,curr,idx+1);
        // }
        temp.add(c[idx]);
        recur(l,temp,c,n,tar,curr+c[idx],idx+1);
        temp.remove(temp.size()-1);
        while (idx + 1 < n && c[idx] == c[idx + 1]) {
            idx++;
        }
        recur(l,temp,c,n,tar,curr,idx+1);

        
    }
}