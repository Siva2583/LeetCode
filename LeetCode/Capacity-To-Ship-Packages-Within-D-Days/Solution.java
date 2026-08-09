1import java.util.Arrays;
2
3class Solution {
4    public static boolean can(int[] w, int days, int curr) {
5        int daysNeeded = 1;
6        int cursum = 0;
7
8        for (int weight : w) {
9            if (weight > curr) {
10                return false;
11            }
12
13            if (cursum + weight > curr) {
14                daysNeeded++;
15                cursum = weight;
16            } else {
17                cursum += weight;
18            }
19        }
20
21        return daysNeeded <= days;
22    }
23
24    public int shipWithinDays(int[] w, int days) {
25        int l = 0;
26        int h = 0;
27        for (int weight : w) {
28            l = Math.max(l, weight);
29            h += weight;
30        }
31
32        int result = h;
33
34        while (l <= h) {
35            int mid = l + (h - l) / 2;
36
37            if (can(w, days, mid)) {
38                result = mid;
39                h = mid - 1;
40            } else {
41                l = mid + 1;
42            }
43        }
44
45        return result;
46    }
47}