class Solution {
    public void deleteMid(Stack<Integer> s) {
        // code here
        int n=s.size();
        int i=1;
        int t=(int)Math.ceil((n+1)/2.0);
        while(!s.isEmpty()){
            if(i==t)
                s.pop();
            i++;
            System.out.print(s.pop()+" ");
        }
    }
}