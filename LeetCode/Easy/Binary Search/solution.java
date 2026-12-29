class Solution {
    public int search(int[] arr, int target) {
        int n=arr.length;
        
        int high=n-1,low=0;
        while(high>=low){
            int mid=(high+low)/2;
            if(arr[mid]==target){
                return(mid);
            }
            if(arr[mid]>target){
                high=mid-1;
            }
            else
                low=mid+1;
        }
        return(-1);
    }
}