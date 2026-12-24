class Solution {
    public String minRemoveToMakeValid(String str) {
        Stack<Integer> s=new Stack<>();
        int n=str.length();
        char[] x=str.toCharArray();
        int[] cs=new int[n];
        for(int i=0;i<n;i++){
            if(x[i]=='('){
                s.push(i);
            }else if(x[i]==')'){
                if(!(s.isEmpty())){
                    s.pop();
                    }
                else{
                    x[i]='*';
                }
            }
        }
        while(!(s.isEmpty())){
            x[s.pop()]='*';
        }
        StringBuilder sb=new StringBuilder();
        for(char c:x){
            if(c!='*'){
                sb.append(c);
            }
        }
        return sb.toString();

    }
}