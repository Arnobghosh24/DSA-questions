/* Structure of a Linked List node
class Node {
    int data;
    Node next;
    Node(int x) {
        data = x;
        next = null;
    }
};*/

class Solution {
    public Node pairwiseSwap(Node head) {
        // code here
        if(head==null)
            return(null);
        Node curr=head;
        while(curr!=null && curr.next!=null)

{


            int t=curr.next.data;
            curr.next.data=curr.data;
            curr.data=t;
            curr=curr.next.next;
        

}
        return(head);
    }
}