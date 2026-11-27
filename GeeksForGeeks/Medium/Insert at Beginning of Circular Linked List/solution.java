/*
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
    public Node insertAtBeginning(Node tail, int key) {
        // code here
        Node node=new Node(key);
        node.next=tail.next;
        tail.next=node;
        return(tail.next.next);
    }
}