class Solution {
    public int[] findy(int[] arr){
        int n=arr.length;
        int[] res=new int[n];
        for(int i=0;i<n;i++){
            int csum=0;
            while(arr[i]>0){
                int r=arr[i]%10;
                csum+=r;
                arr[i]/=10;
                
            }
            res[i]=csum;
        }
        return res;
    }
    public long countPairs(int[] nums, int d) {
        long res=0;
        int n=nums.length;
        HashMap<Integer,List<Integer>> h=new HashMap<>();
        HashMap<Integer,Integer> p=new HashMap<>();
        
        int[] f=findy(nums);
        for(int i=0;i<n;i++){
            int a=f[i];
            List<Integer> l=h.computeIfAbsent(a,k->new ArrayList<>());
            int pt=p.getOrDefault(a,0);
            while(pt<l.size() && i-l.get(pt)>=d){
                pt++;
            }
            p.put(a,pt);
            res+=pt;
            l.add(i);
            //h.put(a,h.getOrDefault(a,new ArayList<>()).add(i));
            // if(h.containsKey(a)){
            //     List<Integer> l=h.get(a);
            //     for(int x:l){
            //         if(i-x>=d){
            //         res++;
            //         }
            //     }
            //     l.add(i);
            //     //h.put(a,l);
            // }else{
            //     List<Integer> l=new ArrayList<>();
            //     l.add(i);
            //     h.put(a,l);
            // }
            //h.put(a,List.of(i));
            //h.computeIfAbsent(a,k->new ArrayList<>()).add(i);
        }
        return res;
        
    }
}