class Solution {
    public int maxArea(int mat[][]) {
        // code here
        int r=mat.length,res=0,c=mat[0].length;
        int arr[]= new int[c];
        Arrays.fill(arr,0);
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                if(mat[i][j]==0)
                    arr[j]=0;
                else
                    arr[j]++;
            }
            res=Math.max(res,help(arr));
        }
        return(res);
    }
    int help(int arr[]){
        int n=arr.length,res=0;
        Stack<Integer> st= new Stack<>();
        for(int i=0;i<n;i++){
            while((st.isEmpty()==false) && arr[st.peek()]>=arr[i]){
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