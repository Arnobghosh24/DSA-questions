class Solution {
    public int[] searchRange(int[] arr, int target) {
        int ans[]={-1,-1};
        int n=arr.length;
        int high=n-1,low=0;
        while(high>=low){
            int mid=(high+low)/2;
            if(arr[mid]==target){
                if((mid==0|| arr[mid-1]!=target)){
                    ans[0]=mid;
                    break;
                }
                high=mid-1;
            }
            else if(arr[mid]>target){
                high=mid-1;
            }
            else
                low=mid+1;
        }
        high=n-1;
        low=0;
        while(high>=low){
            int mid=(high+low)/2;
            if(arr[mid]==target){
                if((mid==n-1|| arr[mid+1]!=target)){
                    ans[1]=mid;
                    break;
                }
                low=mid+1;
            }
            else if(arr[mid]>target){
                high=mid-1;
            }
            else
                low=mid+1;
        }
        return(ans);
    }
}