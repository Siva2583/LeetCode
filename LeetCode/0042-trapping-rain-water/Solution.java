class Solution {
    public int trap(int[] h) {
        Stack<Integer> s=new Stack<>();
        int res=0,n=h.length;
        for(int i=0;i<n;i++){
            while(!(s.isEmpty())&& h[i]>=h[s.peek()]){
                int b=h[s.pop()];
                if(s.isEmpty()) break;
                int lb=Math.min(h[i],h[s.peek()])-b;
                int w=i-s.peek()-1;
                res+=w*lb;
            }
            s.push(i);
        }
        return res;
    }
}