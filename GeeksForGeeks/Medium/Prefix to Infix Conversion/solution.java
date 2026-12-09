class Solution {
    public String preToInfix(String s) {
        // code here
        int n=s.length();
        String ans="",t="+-*/^%";
        Stack<String> st=new Stack<>();
        for(int i=n-1;i>=0;i--){
            String ch=String.valueOf(s.charAt(i));
            if(t.indexOf(ch)!=-1){
                String s1=st.pop();
                String s2=st.pop();
                st.push("("+s1+ch+s2+")");
            }
            else{
                st.push(ch);
            }
        }
        return(st.pop());
    }
}
