class Solution {
    public ArrayList<Integer> calculateSpan(int[] arr) {
        // code here
        int n=arr.length;
        ArrayDeque<Integer>st= new ArrayDeque<>();
        ArrayList<Integer>al = new ArrayList<>();
        al.add(1);
        st.push(0);
        for(int i=1;i<n;i++){
            //System.out.print(st.peek()+"\t");
            while(st.isEmpty()==false && arr[st.peek()]<=arr[i]){
                st.pop();
            }
            //System.out.println(st.peek());
            al.add((st.isEmpty()?i+1:i-st.peek()));
            st.push(i);
        }
        return(al);
        
    }
}