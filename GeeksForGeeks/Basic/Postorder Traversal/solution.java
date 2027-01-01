/* Structure of Binary Tree Node
class Node {
    int data;
    Node left, right;
    Node(int val){
        data = val;
        left = right = null;
    }
}
*/

class Solution {
    public ArrayList<Integer> postOrder(Node root) {
        // code here
        ArrayList<Integer> ans= new ArrayList<Integer>();
        if(root==null)
            return(ans);
        
        ans.addAll(postOrder(root.left));
        ans.addAll(postOrder(root.right));
        ans.add(root.data);
        return(ans);
    }
}