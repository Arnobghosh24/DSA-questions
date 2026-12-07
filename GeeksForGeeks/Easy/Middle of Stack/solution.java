class Solution {
    public int stackMiddle(Stack<Integer> st) {
        // code here
        int n=st.size();
        int ans=0;
        for(int i=0;i<=n/2;i++)
            ans=st.pop();
        return(ans);
    }
}