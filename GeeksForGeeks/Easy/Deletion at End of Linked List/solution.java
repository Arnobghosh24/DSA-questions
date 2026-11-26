/* Linked List Node Structure
class Node
{
    int data;
    Node next;

    Node(int data)
    {
        this.data = data;
        this.next = next;
    }
}
*/

class Solution {
    public Node removeLastNode(Node head) {
        // code here
        Node curr=head;
        if(curr==null)
            return(head);
        if(curr.next==null)
            return(null);
        while(curr.next.next!=null)
            curr= curr.next;
        curr.next=null;
        return(head);
    }
}