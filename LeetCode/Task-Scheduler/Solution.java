1class Solution {
2    public int leastInterval(char[] tasks, int n) {
3        //PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->(a[1]-b[1]));
4        int[] cf=new int[26];
5        for(char c: tasks){
6            cf[c-'A']++;
7        }
8        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
9        for(int f:cf){
10            if(f>0) pq.offer(f);
11        }
12        Queue<int[]> q=new LinkedList<>();
13        int time=0;
14        while(!(pq.isEmpty()) || !(q.isEmpty())){
15            while(!(q.isEmpty()) && q.peek()[1]<=time){
16                pq.offer(q.poll()[0]);
17
18            }
19            if(!(pq.isEmpty())){
20                int maxi=pq.poll();
21                maxi--;
22                if(maxi>0){
23                    q.offer(new int[]{maxi,time+n+1});
24                }
25            }
26            time++;
27        }
28        return time;
29
30
31        
32    }
33}