/* Structure of Linked List Node
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}
*/

class Solution {
    Node deleteNode(Node head, int key) {
        // code here
        if(head==null)
            return(null);
        if(head.data==key){
            if(head.next==null)
                return(null);
            head.data=head.next.data;
            head.next=head.next.next;
            return (head);
        }
        if(head.next.data==key){
            head.next=head.next.next;
            return(head);
        }
        Node curr= head;
        do {
            curr=curr.next;
        }while(curr!=head && curr.next.data!=key);
        if(curr==head)
            return(head);
        curr.next=curr.next.next;
        return(head);
        
    }
}