class Solution {
    public ArrayList<Integer> preGreaterEle(int[] arr) {
        // code here
        int n=arr.length;
        ArrayDeque<Integer>st= new ArrayDeque<>();
        ArrayList<Integer>al = new ArrayList<>();
        al.add(-1);
        st.push(0);
        for(int i=1;i<n;i++){
            while(st.isEmpty()==false && arr[st.peek()]<=arr[i]){
                st.pop();
            }
            al.add((st.isEmpty()?-1:arr[st.peek()]));
            st.push(i);
        }
        return(al);
    }
}