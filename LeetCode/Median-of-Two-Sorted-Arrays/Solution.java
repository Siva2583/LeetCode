1class Solution {
2    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
3        int n1=nums1.length, n2=nums2.length;
4        int[] resultArray = new int[n1+n2];
5        int i=0, j=0, k=0;
6        while(i < n1 && j < n2){
7            if( nums1[i] < nums2[j])
8                resultArray[k++] = nums1[i++];
9             else
10                resultArray[k++] = nums2[j++];
11        }
12
13        while(i < n1)
14            resultArray[k++] = nums1[i++];
15
16        while(j < n2)
17            resultArray[k++] = nums2[j++];    
18
19        int arrLength = resultArray.length;
20        double resultVal = 0.0;
21
22        if(arrLength == 1){
23            return resultArray[0];
24        }
25
26         if(arrLength%2 ==0){
27             resultVal = (resultArray[arrLength/2] + resultArray[(arrLength/2)-1])/2d ;
28             
29         }else{
30             resultVal = resultArray[arrLength/2];
31         }
32
33        return resultVal;}}