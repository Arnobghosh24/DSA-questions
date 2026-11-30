/*  Structure of a doubly linked list node
class Node {
    int data;
    Node next;
    Node prev;
    Node(int x) {
        data = x;
        next = null;
        prev = null;
    }
} */

class Solution {
    public boolean isCircular(Node head) {
        // code here
        Node cur =head;
        do {
            cur=cur.next;
        }while(cur!=null && cur.next!=head);
        if(cur==null)
            return(false);
        return(true);
    }
}