1import java.util.*;
2
3class Solution {
4    public int leastInterval(char[] tasks, int n) {
5
6        // Count frequencies
7        int[] cf = new int[26];
8
9        for (char c : tasks) {
10            cf[c - 'A']++;
11        }
12        PriorityQueue<Integer> pq =
13                new PriorityQueue<>(Collections.reverseOrder());
14
15        for (int f : cf) {
16            if (f > 0) {
17                pq.offer(f);
18            }
19        }
20        Queue<int[]> q = new LinkedList<>();
21        int time = 0;
22        while (!pq.isEmpty() || !q.isEmpty()) {
23            while (!q.isEmpty() && q.peek()[1] <= time) {
24                pq.offer(q.poll()[0]);
25            }
26            if (!pq.isEmpty()) {
27                int freq = pq.poll();
28                freq--;
29                if (freq > 0) {
30                    q.offer(new int[]{freq, time + n + 1});
31                }
32            }
33            time++;
34        }
35        return time;
36    }
37}