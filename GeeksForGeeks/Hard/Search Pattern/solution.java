class Solution {
    ArrayList<Integer> search(String pat, String txt) {
        // code here
        ArrayList<Integer> al = new ArrayList<Integer>();
        int n=txt.length(),m=pat.length(),i=1,j=0,len=0,lps[]=new int [m+1];
        while(i<m){
            if(pat.charAt(i)==pat.charAt(len)){
                lps[i]=len+1;
                len++;
                i++;
            }
            else{
                if(len==0){
                    lps[i]=0;
                    i++;
                }
                else
                    len=lps[len-1];
            }
        }
        
        i=0;
        while(i<n){
            if(pat.charAt(j)==txt.charAt(i)){
                i++;
                j++;
            }
            if(j==m){
                al.add(i-j);
                j=lps[j-1];
            }
            else if (i<n && pat.charAt(j)!=txt.charAt(i)){
                if(j==0){
                    i++;
                }
                else
                    j=lps[j-1];
            }
        }
    
        return(al);
    }
    
}