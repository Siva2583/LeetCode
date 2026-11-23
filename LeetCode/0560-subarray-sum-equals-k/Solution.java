class Solution {
    public int subarraySum(int[] nums, int k) 
    {
        int n=nums.length;
        int[] pre=new int[n];
        pre[0]=nums[0];
        int cnt=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=1;i<n;i++)
        {
            pre[i]=pre[i-1]+nums[i];
        }
        for(int i=0;i<n;i++)
        {
            if(pre[i]==k)
            {
                cnt++;
            }
            
            if(map.containsKey(pre[i]-k))
            {
                cnt+=map.get(pre[i]-k);
            }

            map.put(pre[i],map.getOrDefault(pre[i],0)+1);
        }
        return cnt;
    }
}