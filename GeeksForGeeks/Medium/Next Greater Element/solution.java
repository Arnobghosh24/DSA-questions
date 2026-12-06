class Solution {
    public ArrayList<Integer> nextLargerElement(int[] arr) {
        // code here
        ArrayList<Integer> al = new ArrayList<>();
        int n=arr.length;
        ArrayDeque<Integer> st= new ArrayDeque<>();
        al.add(-1);
        st.push(n-1);
        for(int i=n-2;i>=0;i--){
            while((st.isEmpty()==false) && (arr[st.peek()]<=arr[i])){
                st.pop();
            }
            al.add(0,(st.isEmpty())?-1:arr[st.peek()]);
            st.push(i);
        }
        return(al);
    }
}