/* Structure of Binary Tree Node 
class Node {
    int data;
    Node left;
    Node right;

    Node(int val) {
        data = val;
        left = right = null;
    }
};*/

class Solution {
    public ArrayList<Integer> kdistance(Node root, int k) {
        // code here
        ArrayList<Integer> ans=new ArrayList<Integer>();
        if(root==null)
            return(ans);
        if(k==0){
            ans.add(root.data);
            return(ans);
        }
        ans.addAll(kdistance(root.left,k-1));
        ans.addAll(kdistance(root.right,k-1));
        return(ans);
    }
};