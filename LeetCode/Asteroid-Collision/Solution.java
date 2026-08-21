1class Solution {
2    public int[] asteroidCollision(int[] as) {
3        Stack<Integer> s=new Stack<>();
4        int cnt=0;
5        int i=0,n=as.length;
6        boolean[] b=new boolean[as.length];
7        while(i<n){
8            if(as[i]>0){
9                s.push(i++);
10                continue;
11            }
12            else{
13                while(!(s.isEmpty()) && (as[s.peek()]<-(as[i]))){
14                    b[s.pop()]=true;
15
16                }
17                if(s.isEmpty()){
18                    i++;
19                    continue;
20                }
21                else if(as[s.peek()]==(-as[i])){
22                    b[s.pop()]=true;
23                    b[i]=true;
24                    i++;
25                    continue;
26                }
27                else{
28                    b[i]=true;
29                    i++;
30                    continue;
31
32                }
33            }
34
35        }
36        int c=0;
37        for(int j=0;j<n;j++){
38            if(!(b[j])){
39                c++;
40            }
41
42        }
43        int[] res=new int[c];
44        int k=0;
45        for(int j=0;j<n;j++){
46            if(!(b[j])){
47                res[k++]=as[j];
48
49            }
50        }
51        return res;
52    }
53}