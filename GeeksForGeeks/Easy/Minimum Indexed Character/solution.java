class Solution {
    public int minIndexChar(String s1, String s2) {
        // code here
        boolean all[]= new boolean[26];
        int n1=s1.length(),n2=s2.length();
        Arrays.fill(all,false);
        for(int i=0;i<n2;i++)
            all[s2.charAt(i)-'a']=true;
        for(int i=0;i<n1;i++)
            if(all[s1.charAt(i)-'a'])
                return(i);
        return(-1);
    }
}