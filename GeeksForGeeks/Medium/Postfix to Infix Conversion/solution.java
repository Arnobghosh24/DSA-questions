class Solution {
    static String postToInfix(String s) {
        // code here
        int n=s.length();
        Stack<String> st = new Stack<>();
        String t="+-*/%^";
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(t.indexOf(ch)!=-1){
                String s1=st.pop();
                String s2=st.pop();
                st.push("("+s2+ch+s1+")");
            }
            else
                st.push(String.valueOf(ch));
        }
        return(st.pop());
        
    }
}