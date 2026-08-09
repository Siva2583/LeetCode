1class Solution {
2    public static boolean can(int[] p, int mid, int t) {
3    if (mid == 0) return false;
4    long mini = t;
5    for (int i = 0; i < p.length; i++) {
6        long hoursNeeded = p[i] / mid;
7        if (p[i] % mid != 0) {
8            hoursNeeded++;
9        }
10        mini -= hoursNeeded;
11        if (mini < 0) return false;
12    }
13    return mini >= 0;
14}
15    public int minEatingSpeed(int[] p, int t) {
16        Arrays.sort(p);
17        int sum1=0;
18        for (int pile : p) {
19            sum1 = Math.max(sum1, pile);
20        }
21        int l=1;
22        int maxi=sum1;
23        int h=sum1;
24        while(l<=h){
25            int mid=l+(h-l)/2;
26            if(can(p,mid,t)){
27                maxi=mid;
28                h=mid-1;
29            }else{
30                l=mid+1;
31            }
32        }
33        return maxi;
34        
35    }
36}