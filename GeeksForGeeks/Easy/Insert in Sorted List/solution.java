/* Definition of a Linked List Node
class Node {
    int data;
    Node next;

    Node(int val) {
        data = val;
        next = null;
    }
}*/

class Solution {
    public Node sortedInsert(Node head, int key) {
        // code here
        Node node=new Node(key);
        if(head.data>=key){
            node.next=head;
            return(node);
        }
        Node curr=head;
        while(curr.next!=null && curr.next.data<key){
            curr=curr.next;
        }
        node.next=curr.next;
        curr.next=node;
        return(head);
    }
}