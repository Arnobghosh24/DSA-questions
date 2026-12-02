/* class Node {
    int data;
    Node next;
    Node prev;

    Node(int d) {
        data = d;
        next = null;
        prev = null;
    }
} */

class Solution {
    public Node createDLL(int arr[]) {
        // code here
        int n=arr.length;
        Node head=new Node(arr[0]);
        head.prev=null;
        Node prev=head;
        Node node=head;
        for(int i=1;i<n;i++){
            node = new Node(arr[i]);
            node.prev=prev;
            prev.next=node;
            prev=node;
        }
        node.next=null;
        return(head);
    }
}