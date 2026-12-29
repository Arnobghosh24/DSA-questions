class Solution {
    public boolean validateOp(int[] a, int[] b) {
        // code here
        Stack<Integer> st= new Stack<>();
        int n=a.length,j=0;
        for(int i=0;i<n;){
            if(st.isEmpty()){
                st.push(a[i]);
                i++;
                //System.out.println("em "+st.peek());
            }
            while(j<n && i<n && !st.isEmpty() && b[j]!=st.peek()){
                st.push(a[i]);
                //System.out.println("push "+st.peek());
                i++;
            }
            while(j<n && !st.isEmpty() && b[j]==st.peek()){
                //System.out.println("pop "+st.peek()+" ");
                st.pop();
                //System.out.println(st.isEmpty());
                //System.out.println(st);
                j++;
            }
        }
        if(st.isEmpty())
            return(true);
        return(false);
    }
}