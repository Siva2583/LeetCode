class Solution {
    public List<List<String>> findMismatchedSegments(String s1, String s2) {
        List<List<String>> res=new ArrayList<>();
        int i=0,j=0;
        int n=s1.length();
        while(i<n && j<n){
            if(s1.charAt(i)==s2.charAt(j)){
                i++;
                j++;
            }else{
                String a=new String();
                String b=new String();
                List<String> t=new ArrayList<>();
                while(i<n && j<n && s1.charAt(i)!=s2.charAt(j)){
                    a=a+s1.charAt(i++)+"";
                    b=b+s2.charAt(j++)+"";
                }
                t.add(a);
                t.add(b);
                res.add(t);
            }
        }
        return res;
        
    }
}