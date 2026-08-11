1class Solution {
2    public int largestRectangleArea(int[] h) {
3        int n = h.length;
4        int[] pse = new int[n];
5        int[] nse = new int[n];
6        Stack<Integer> st = new Stack<>();
7
8        for (int i = 0; i < n; i++) {
9            while (!st.isEmpty() && h[st.peek()] >= h[i]) st.pop();
10            pse[i] = st.isEmpty() ? -1 : st.peek();
11            st.push(i);
12        }
13        st.clear();
14        for (int i = n - 1; i >= 0; i--) {
15            while (!st.isEmpty() && h[st.peek()] >= h[i]) st.pop();
16            nse[i] = st.isEmpty() ? n : st.peek();
17            st.push(i);
18        }
19
20        int maxArea = 0;
21        for (int i = 0; i < n; i++) {
22            int width = nse[i] - pse[i] - 1;
23            maxArea = Math.max(maxArea, h[i] * width);
24        }
25        return maxArea;
26    }
27}