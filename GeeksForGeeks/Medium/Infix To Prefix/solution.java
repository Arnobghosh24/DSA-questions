class Solution {
    static String infixToPrefix(String str) {
        // code here
        int n=str.length();
        Stack <Character> st=new Stack<>();
        String t="+-*/^()",ans="";
        for(int i=n-1;i>=0;i--){
            char ch=str.charAt(i);
            if(t.indexOf(ch)!=-1){
                if(st.isEmpty() || ch==')')
                    st.push(ch);
                else if(ch=='('){
                    while(!st.isEmpty() && st.peek()!=')'){
                        ans=ans+st.pop();
                    }
                    st.pop();
                }
                else{
                    while(!st.isEmpty() && ( (st.peek()=='^' && ch=='^') || pre(st.peek())>pre(ch) ))
                        ans=ans+st.pop();
                    st.push(ch);
                }
                
            }
            else
                ans=ans+ch;
        }
        while(!st.isEmpty())
            ans=ans+st.pop();
        //System.out.println(ans);
        
        ans=rev(ans);
        return (ans);
    }
    
    static int pre(char ch){
        if(ch=='^')
            return(3);
        if(ch=='*'||ch=='/')
            return(2);
        if(ch=='+'|| ch=='-')
            return(1);
        return(0);
    }
    
    static String rev(String str){
        int n=str.length();
        String s="";
        for(int i=n-1;i>=0;i--)
            s=s+str.charAt(i);
        return(s);
    }
}