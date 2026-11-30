/* Structure of Doubly Linked List Node
class Node
{
    int data;
    Node next;
    Node prev;
    Node(int data)
    {
        this.data = data;
        next = prev = null;
    }
}
*/

class Solution {
    Node insertAtPos(Node head, int p, int x) {
        // code here
        int i=0;
        Node node=new Node(x);
        Node curr=head;
        while(curr.next!=null && i<p){
            curr=curr.next;
            i++;
        }
        if(curr.next==null){
            node.next=curr.next;
            node.prev=curr;
            curr.next=node;
        }
        else{
            node.next=curr.next;
            node.prev=curr;
            node.next.prev=node;
            curr.next=node;
        }
        return(head);
        
        
    }
}