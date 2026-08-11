1class Solution {
2    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
3        List<Integer> s = new ArrayList<>();
4
5        for (int num : nums1) {
6            s.add(num);
7        }
8        for (int num : nums2) {
9            s.add(num);
10        }
11
12        Collections.sort(s);
13        int total = s.size();
14
15        // If odd length, return middle
16        if (total % 2 != 0) {
17            return s.get(total / 2);
18        }
19        // If even, return average of two middles
20        int mid1 = total / 2;
21        int mid2 = mid1 - 1;
22        return (s.get(mid1) + s.get(mid2)) / 2.0;
23    }
24}
25