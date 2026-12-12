class Solution {
    public int lengthOfLongestSubstring(String s) {
        
        int n=s.length();
        int[] cs=new int[128];
        int l=0,maxi=0;
        for(int r=0;r<n;r++){
            char ch=s.charAt(r);
            cs[ch]++;
            while(l<=r && cs[ch]>1){
                cs[s.charAt(l)]--;
                l++;
            }
            maxi=Math.max(maxi,r-l+1);
        }return maxi;
    }
}