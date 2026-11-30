class Solution {
    public int removeDuplicates(int[] nums) {
        int n=nums.length,e=0;
        for (int i=1;i<n;i++){
            if(nums[e]!=nums[i]){
                e++;
                nums[e]=nums[i];
            }
        }
        return(e+1);
    }
}