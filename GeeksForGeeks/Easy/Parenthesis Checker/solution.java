class Solution {
    public boolean isBalanced(String s) {
        // code here
        int n=s.length();
        ArrayDeque<Character> al=new ArrayDeque<>(s.length());
        String t="({[",t1=")}]";
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(t.indexOf(ch)!=-1)
                al.push(ch);
            else{
                if(al.isEmpty())
                    return(false);
                if(equi(al.pop(),ch))
                    continue;
                else
                    return(false);
            }
        }
        if(al.isEmpty())
            return(true);
        return(false);
    }
    
    boolean equi (char a,char b){
        if((a=='('&& b==')')||(a=='{'&& b=='}')||(a=='['&& b==']'))
            return(true);
        return(false);
    }
}
