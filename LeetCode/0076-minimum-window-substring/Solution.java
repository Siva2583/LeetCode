class Solution {
    // public boolean isan(int[] freq){
    //     for(int c:freq){
    //         if(c!=0) return false;
    //     }return true;
    // }
    public String minWindow(String s, String t) {
        
        int n=s.length(),m=t.length();
        if(n<m) return "";
        ///StringBuilder sb=new StringBuilder("");
        int mini=Integer.MAX_VALUE;
        int bs=0,req=m,l=0;
        int[] freq=new int[128];
        for(char c:t.toCharArray()){
            freq[(c)]++;
        }
        for(int r=0;r<n;r++){
            if(freq[s.charAt(r)]>0){
                req--;
            }freq[s.charAt(r)]--;
            while(req==0){
                if(mini>r-l+1){
                    mini=r-l+1;
                    bs=l;
                }
                char lc=s.charAt(l);
                freq[lc]++;
                if(freq[lc]>0){
                    req++;
                }
                l++;

            }
        }
        return (mini==Integer.MAX_VALUE)?(""):s.substring(bs,bs+mini);
        // if(isan(freq) && mini>m){
        //     mini=m;
        //     sb=s.substring(0,m);

        // }
        // for(int i=1;i<n-m+1;i++){
        //     if(t.indexOf(s.charAt(i-1))!=-1){
        //         freq[s.charAt(i-1)]++;
        //     }
        //     if(t.indexOf(s.charAt(n-i+1))!=-1){
        //         freq[s.charAt(n-i+1)]--;
        //     }
        //     if(isan(freq) && mini>(n-i+1)-i+1){
        //         sb=s.substring(i,(n-i));
        //     }
        // }
        //return new String(sb);
        
    }
}