class Solution {
    static ArrayList<Integer> leaders(int arr[]) {
        // code here
        ArrayList<Integer> al = new ArrayList<Integer>();
        int n=arr.length,max=arr[n-1];
        al.add(arr[n-1]);
        for(int i=n-2;i>=0;i--){
            int t=arr[i];
            if(t>=max){
                max=t;
                al.add(max);
            }
        }
        Collections.reverse(al);
        return(al);
    }
}
