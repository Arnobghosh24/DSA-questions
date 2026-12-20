class Solution {
    public ArrayList<Integer> prefSum(int[] arr) {
        // code here
        ArrayList<Integer> al = new ArrayList<Integer>();
        al.add(arr[0]);
        int sum=arr[0],n=arr.length;
        for(int i=1;i<n;i++){
            sum+=arr[i];
            al.add(sum);
        }
        return(al);
        
    }
}