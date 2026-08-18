1class Solution {
2    public long subArrayRanges(int[] nums) {
3        int n = nums.length;
4        long res = 0;
5
6        int[] pMin = new int[n];
7        int[] nMin = new int[n];
8        int[] pMax = new int[n];
9        int[] nMax = new int[n];
10
11        int[] st = new int[n + 1];
12        int top;
13
14        top = 0;
15        for (int i = 0; i < n; i++) {
16            while (top > 0 && nums[st[top - 1]] >= nums[i]) {
17                top--;
18            }
19            pMin[i] = top == 0 ? -1 : st[top - 1];
20            st[top++] = i;
21        }
22
23        top = 0;
24        for (int i = n - 1; i >= 0; i--) {
25            while (top > 0 && nums[st[top - 1]] > nums[i]) {
26                top--;
27            }
28            nMin[i] = top == 0 ? n : st[top - 1];
29            st[top++] = i;
30        }
31
32        top = 0;
33        for (int i = 0; i < n; i++) {
34            while (top > 0 && nums[st[top - 1]] <= nums[i]) {
35                top--;
36            }
37            pMax[i] = top == 0 ? -1 : st[top - 1];
38            st[top++] = i;
39        }
40
41        top = 0;
42        for (int i = n - 1; i >= 0; i--) {
43            while (top > 0 && nums[st[top - 1]] < nums[i]) {
44                top--;
45            }
46            nMax[i] = top == 0 ? n : st[top - 1];
47            st[top++] = i;
48        }
49
50        for (int i = 0; i < n; i++) {
51            long maxCount = (long) (i - pMax[i]) * (nMax[i] - i);
52            long minCount = (long) (i - pMin[i]) * (nMin[i] - i);
53
54            res += (maxCount - minCount) * nums[i];
55        }
56
57        return res;
58    }
59}