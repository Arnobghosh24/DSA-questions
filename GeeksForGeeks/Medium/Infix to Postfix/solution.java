class Solution {
    public static String infixToPostfix(String s) {
        // code here
        String ans="",t="+-*/^(),";
        Stack<Character> st= new Stack<>();
        int n=s.length();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(t.indexOf(ch)!=-1){
                if(ch==')'){
                    while(!st.isEmpty() && st.peek()!='(')
                        ans=ans+st.pop();
                    st.pop();
                }
                else{
                    if(ch=='(' || st.isEmpty())
                        st.push(ch);
                    else {
                        while(!st.isEmpty() && st.peek()!='(' && (!(st.peek()=='^'&& ch=='^') && numb(st.peek())>=numb(ch)))
                            ans=ans+st.pop();
                        st.push(ch);
                    }
                }
            }
            else
                ans=ans+ch;
        }
        while(!st.isEmpty()){
            ans=ans+st.pop();
        }
        return(ans);
    }
    static int numb (char ch){
        String arr[]={"","+-","*/","^"};
        for(int i=1;i<4;i++){
            int n=arr[i].length();
            for(int j=0;j<n;j++)
                if(ch==arr[i].charAt(j))
                    return(i);
        }
        return(10);
    }
}