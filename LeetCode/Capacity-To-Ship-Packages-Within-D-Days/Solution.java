1import java.util.Arrays;
2
3class Solution {
4    public static boolean can(int[] w, int days, int curr) {
5        int res=1;
6        int cursum=0;
7        for(int wt:w){
8            if(wt>curr) return false;
9            if(cursum+wt>curr){
10                res++;
11                cursum=wt;
12            }else{
13                cursum+=wt;
14            }
15
16
17        }
18
19        return res <= days;
20    }
21
22    public int shipWithinDays(int[] w, int days) {
23        int l = 0;
24        int h = 0;
25        for (int weight : w) {
26            l = Math.max(l, weight);
27            h += weight;
28        }
29
30        int result = 0;
31
32        while (l <= h) {
33            int mid = l + (h - l) / 2;
34
35            if (can(w, days, mid)) {
36                result = mid;
37                h = mid - 1;
38            } else {
39                l = mid + 1;
40            }
41        }
42
43        return result;
44    }
45}