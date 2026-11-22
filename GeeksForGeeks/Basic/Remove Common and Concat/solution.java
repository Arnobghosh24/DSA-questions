class Solution {
    public static String concatenatedString(String s1, String s2) {
        // code here
        int all[] = new int[256];
        int n1=s1.length(),n2=s2.length();
        String ans="";
        Arrays.fill(all,0);
        for(int i=0;i<n1;i++)
            all[(int)s1.charAt(i)]=1;
        for(int i=0;i<n2;i++){
            int t=all[(int)s2.charAt(i)];
            if(t==1)
                all[(int)s2.charAt(i)]=3;
            else if(t==0)
                all[(int)s2.charAt(i)]=2;
        }
        for(int i=0;i<n1;i++){
            int t=all[(int)s1.charAt(i)];
            if(t==1)
                ans=ans+s1.charAt(i);
        }
        for(int i=0;i<n2;i++){
            int t=all[(int)s2.charAt(i)];
            if(t==2)
                ans=ans+s2.charAt(i);
        }
        
        return((ans.length()>0)?ans:"-1");
            
        
    }
}
