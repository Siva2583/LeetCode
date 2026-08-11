1class Solution {
2    public int largestRectangleArea(int[] h) {
3        int n = h.length;
4        int[] pse = new int[n];
5        int[] nse = new int[n];
6        Stack<Integer> st = new Stack<>();
7
8        for (int i = 0; i < n; i++) {
9            while (!st.isEmpty() && h[st.peek()] > h[i]){ 
10                nse[st.pop()]=i;
11            }
12            //pse[i] = st.isEmpty() ? -1 : st.peek();
13            st.push(i);
14        }
15        while(!st.isEmpty()) nse[st.pop()]=n;
16        st.clear();
17        for (int i = n-1; i>=0; i--) {
18            while (!st.isEmpty() && h[st.peek()] > h[i]){ 
19                pse[st.pop()]=i;
20            }
21            //pse[i] = st.isEmpty() ? -1 : st.peek();
22            st.push(i);
23        }
24        while(!st.isEmpty()) pse[st.pop()]=-1;
25        int maxArea = 0;
26        for (int i = 0; i < n; i++) {
27            int width = nse[i] - pse[i] - 1;
28            maxArea = Math.max(maxArea, h[i] * width);
29        }
30        return maxArea;
31    }
32}