class Solution {
    public static int getMaxArea(int arr[]) {
        // code here
        int n=arr.length;
        ArrayDeque<Integer> st=new ArrayDeque<>(n);
        int res=0;
        for(int i=0;i<n;i++){
            while(st.isEmpty()==false && arr[st.peek()]>=arr[i]){
                int t=st.pop();
                int curr=arr[t]*((st.isEmpty())?i:(i-st.peek()-1));
                res=Math.max(res,curr);
            }
            st.push(i);
        }
        while(!st.isEmpty()){
            int t=st.pop();
            int curr=arr[t]*((st.isEmpty())?n:(n-st.peek()-1));
            res=Math.max(res,curr);
        }
        return(res);
        
    }
}
