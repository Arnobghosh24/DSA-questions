/* Structure of Linked List Node
class Node {
    int data;
    Node next;
    Node random;

    Node(int x) {
        data = x;
        next = null;
        random = null;
    }
}*/

class Solution {
    public Node cloneLinkedList(Node head) {
        // code here
        if(head==null)
            return(head);
        Node curr=head;
        while(curr!=null){
            Node next=curr.next;
            curr.next=new Node(curr.data);
            curr.next.next=next;
            curr=next;
        }
        for(
            curr=head;curr!=null;curr=curr.next.next){
            curr.next.random=(curr.random==null)?null:curr.random.next;
            
        }
        Node h2=head.next;
        Node clone=h2;
        for(curr=head;curr!=null;curr=curr.next){
            curr.next=curr.next.next;
            clone.next=(clone.next==null)?null:clone.next.next;
            clone=clone.next;
        }
        return(h2);
    }
}