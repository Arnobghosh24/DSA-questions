class Solution {
    public int modified(String s) {
        //  code here
        int n=s.length(),ans=0,tt=1;
        char ch=s.charAt(0);
        for(int i=1;i<n;i++){
            if(ch==s.charAt(i)){
                tt++;
                if(tt==3){
                    tt=1;
                    ans++;
                }
            }
            else{
                tt=1;
                ch=s.charAt(i);
            }
        }
        return(ans);
    }
}