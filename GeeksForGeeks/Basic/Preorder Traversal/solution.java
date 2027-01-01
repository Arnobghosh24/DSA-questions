/* Structure of Tree Node
class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}*/

class Solution {
    public ArrayList<Integer> preOrder(Node root) {
        //  code here
        ArrayList<Integer> ans=new ArrayList<Integer>();
        
        if(root==null)
            return (ans);
            
        ArrayList<Integer> left=new ArrayList<Integer>();
        ArrayList<Integer> right=new ArrayList<Integer>();
        
        left=preOrder(root.left);
        right=preOrder(root.right);
        
        ans.add(root.data);
        ans.addAll(left);
        ans.addAll(right);
        return(ans);
    }
}