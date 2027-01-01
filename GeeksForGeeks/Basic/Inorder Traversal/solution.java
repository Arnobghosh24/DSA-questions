/* Structure of Binary Tree Node
class Node {
    int data;
    Node left, right;
    Node(int item){
        data = item;
        left = right = null;
    }
}*/

class Solution {
    public ArrayList<Integer> inOrder(Node root) {
        // code here
        ArrayList<Integer> ans= new ArrayList<Integer>();
        if(root==null)
            return(ans);
        ArrayList<Integer> left= new ArrayList<Integer>();
        ArrayList<Integer> right= new ArrayList<Integer>();
        left=inOrder(root.left);
        right=inOrder(root.right);
        ans.addAll(left);
        ans.add(root.data);
        ans.addAll(right);
        return(ans);
    }
}