class Solution {
    public int evaluatePostfix(String[] arr) {
        // code here
        Stack<String> st= new Stack<>();
        String t="+-*/^";
        int n=arr.length,ans=0;
        for(int i=0;i<n;i++){
            if(t.indexOf(arr[i])!=-1){
                int n1=Integer.parseInt(st.pop());
                int n2=Integer.parseInt(st.pop());
                switch(arr[i]){
                    case("+"):
                        st.push(Integer.toString(n1+n2));
                        break;
                    case("*"):
                        st.push(Integer.toString(n1*n2));
                        break;
                    case("-"):
                        st.push(Integer.toString(n2-n1));
                        break;
                    case("/"):
                        st.push(Integer.toString((int)Math.floor((double)n2/n1)));
                        break;
                    case("^"):
                        st.push(Integer.toString((int)Math.pow(n2,n1)));
                        break;
                }
            }
            else
                st.push(arr[i]);
        }
        return(Integer.parseInt(st.pop()));
        
    }
}