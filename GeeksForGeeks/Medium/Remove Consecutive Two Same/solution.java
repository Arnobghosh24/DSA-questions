class Solution {
    public String removePair(String s) {
        // code here
         Stack <Character> st= new Stack<>();
        int n=s.length()-1;
        for(int i=n;i>=0;i--)

{


            if(st.isEmpty())
                st.push(s.charAt(i));
            else

{


                if(st.peek()==s.charAt(i))
                    st.pop();
                else

{


                    st.push(s.charAt(i));
                

}
            

}
        

}
        if(st.isEmpty())
            return("-1");
        s="";
        while(!st.isEmpty())

{


            s=s+st.pop();
        

}
        return(s);
    }
}