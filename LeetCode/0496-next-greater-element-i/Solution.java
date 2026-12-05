class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int n=nums2.length;
        int[] res=new int[nums1.length];
        HashMap<Integer,Integer> h=new HashMap<>();
        Stack<Integer> s=new Stack<>();
        for(int i=0;i<n;i++){
            while(!(s.isEmpty())&&s.peek()<nums2[i]){
                h.put(s.pop(),nums2[i]);
            }s.push(nums2[i]);
        }
        
        for(int i=0;i<res.length;i++){
            res[i]=h.getOrDefault(nums1[i],-1);
        }
        return res;
    }
}