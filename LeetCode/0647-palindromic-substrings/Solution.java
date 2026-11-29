class Solution {
    public int isPal(String s,int l,int r){
        int cnt=0;
        while(l>=0 && r<=s.length()-1){
            if(s.charAt(l)==s.charAt(r)){
                l--;
                r++;
                cnt++;
            }else{
                break;
            }
        }
        return cnt;
    }
    public int countSubstrings(String s) {
        int mo=0,a1=0,a2=0;
        for(int i=0;i<s.length();i++){
            int co=isPal(s,i,i);
            int ce=isPal(s,i,i+1);
            //int cur=(co[1]-co[0]+2>ce[1]-ce[0]+2)?(co[1]-co[0]+2):(ce[1]-ce[0]+2)
            mo=mo+co+ce;
         

        }
        return mo;
        
    }
}
