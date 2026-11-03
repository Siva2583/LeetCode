class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> r=new ArrayList<>();
        back(r,"",0,0,n);
        return r;
        
    }
    private void back(List<String> r,String c,int a,int b,int maxi){
        if(c.length()==maxi*2){
            r.add(c);
            return;
        }if(a<maxi){
            back(r,c+"(",a+1,b,maxi);
        }if(b<a){
            back(r,c+")",a,b+1,maxi);
        }

    }
}