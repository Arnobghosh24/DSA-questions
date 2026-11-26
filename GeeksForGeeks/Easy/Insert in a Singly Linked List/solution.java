/* Structure of Linked List Node
class Node {
    int data;
    Node next;
    Node(int x) {
        this.data = x;
        this.next = null;
    }
} */
class Solution {
    public Node insertPos(Node head, int pos, int val) {
        // code here
        Node temp=new Node(val);
        if(pos==1){
            temp.next=head;
            return(temp);
        }
        Node curr= head;
        for(int i=1;i<pos-1 && curr.next!=null;i++)
            curr = curr.next;
        if(curr==null)
            return(head);
        temp.next=curr.next;
        curr.next=temp;
        return(head);
    }
}