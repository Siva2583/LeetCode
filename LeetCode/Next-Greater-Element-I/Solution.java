1class Solution {
2    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
3        int n=nums2.length;
4        int[] res=new int[nums1.length];
5        HashMap<Integer,Integer> h=new HashMap<>();
6        Stack<Integer> s=new Stack<>();
7        for(int i=0;i<n;i++){
8            while(!(s.isEmpty()) && s.peek()<nums2[i]){
9                h.put(s.pop(),nums2[i]);
10            }
11            s.push(nums2[i]);
12        }
13        while(!(s.isEmpty())){
14            h.put(s.pop(),-1);
15        }
16        for(int i=0;i<res.length;i++){
17            res[i]=h.get(nums1[i]);
18        }
19        return res;
20    }
21}