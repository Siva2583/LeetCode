class Solution {
    public int calculate(String s) {
        Stack<Integer> st=new Stack<>();
        int sign=1,num=0,curr=0;
        for(char c:s.toCharArray()){
            if(Character.isDigit(c)){
                num=num*10+(c-'0');
            }else if(c=='+'){
                curr+=num*sign;
                num=0;
                sign=1;
            }
            else if(c=='-'){
                curr+=num*sign;
                num=0;
                sign=-1;
            }
            else if(c=='('){
                st.push(curr);
                st.push(sign);
                curr=0;
                sign=1;
            }
            else if(c==')'){
                curr+=sign*num;
                num=0;
                curr*=st.pop();
                curr+=st.pop();
            }
        }
        return curr+sign*num;
    }
}