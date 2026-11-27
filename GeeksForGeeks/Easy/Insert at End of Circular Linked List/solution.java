/* Structure of Circular Linked List node
class Node {
public:
    int data;
    Node *next;

    Node(int x) {
        data = x;
        next = null;
    }
};*/
class Solution {
    public Node insertAtEnd(Node head, int key) {
        // code here
        Node node = new Node(key);
        if(head==null)
            return(node);
        Node curr=head;
        do{
            curr=curr.next;
        }while(curr.next!=head);
        curr.next=node;
        node.next=head;
        return(head);
    }
};