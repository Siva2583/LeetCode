class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> h=new HashMap<>();
        int n=nums.length;
        int[] pref=new int[n+1];
        for(int i=0;i<n;i++){
            pref[i+1]=pref[i]+nums[i];
        }
        int cnt=0;
        for(int a:pref){
            if(h.containsKey(a-k)){
                cnt+=h.get(a-k);
            }
            h.put(a,h.getOrDefault(a,0)+1);
        }return cnt;
    }
}