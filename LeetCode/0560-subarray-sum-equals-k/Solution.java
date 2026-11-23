class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> h=new HashMap<>();
        h.put(0,1);
        int sum=0,c=0;
        for(int num:nums){
            sum+=num;
            if(h.containsKey(sum-k)){
                c+=h.get(sum-k);
            }
            h.put(sum,h.getOrDefault(sum,0)+1);
        }
        return c;
    }
}