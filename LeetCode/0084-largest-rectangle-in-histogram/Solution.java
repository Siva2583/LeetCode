class Solution {
    public int largestRectangleArea(int[] h) {
        int n = h.length;
        int[] pse = new int[n];
        int[] nse = new int[n];
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && h[st.peek()] > h[i]){ 
                nse[st.pop()]=i;
            }
            //pse[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }
        while(!st.isEmpty()) nse[st.pop()]=n;
        st.clear();
        for (int i = n-1; i>=0; i--) {
            while (!st.isEmpty() && h[st.peek()] > h[i]){ 
                pse[st.pop()]=i;
            }
            //pse[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }
        while(!st.isEmpty()) pse[st.pop()]=-1;
        int maxArea = 0;
        for (int i = 0; i < n; i++) {
            int width = nse[i] - pse[i] - 1;
            maxArea = Math.max(maxArea, h[i] * width);
        }
        return maxArea;
    }
}