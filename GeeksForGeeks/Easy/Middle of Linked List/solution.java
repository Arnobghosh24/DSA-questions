/* Linked List Node Structure
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
} */

class Solution {
    int getMiddle(Node head) {
        // code here
        if(head.next==null)
            return(head.data);
        int c=1;
        Node curr=head;
        while(curr.next!=null){
            curr=curr.next;
            c++;
        }
        if(c%2==0)
            c++;
        c=(int)Math.ceil(c/2.0);
        int k=1;
        curr=head;
        while(k<c){
            k++;
            curr=curr.next;
        }
        return(curr.data);
        //int 
    }
}