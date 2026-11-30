/* Structure of Linked List Node
class Node {
    int data;
    Node next;
    Node(int x) {
        data = x;
        next = null;
    }
} */

class Solution {
    public int getKthFromLast(Node head, int k) {
        // code here
        int i=1;
        Node curr=head;
        while(curr.next!=null && i<k){
            i++;
            curr=curr.next;
        }
        if(i<k)
            return(-1);
        Node ans=head;
        while(curr.next!=null){
            curr = curr.next;
            ans=ans.next;
        }
        return(ans.data);
        
    }
}