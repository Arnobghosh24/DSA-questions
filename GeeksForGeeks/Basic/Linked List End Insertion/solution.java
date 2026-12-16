/*
class Node{
    int data;
    Node next;

    Node(int x){
        data = x;
        next = null;
    }
}
*/
class Solution {
    public Node insertAtEnd(Node head, int x) {
        // code here
        Node curr= new Node(x);
        if(head==null){
            head=curr;
            return(head);
        }
        Node new_n= head;
        while(new_n.next!=null)
            new_n=new_n.next;
        new_n.next=curr;
        return(head);
    }
}