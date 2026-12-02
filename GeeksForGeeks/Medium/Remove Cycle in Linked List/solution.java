/* Structure of Linked List Node
class Node {
    int data;
    Node next;
    Node(int val) {
        data = val;
        next = null;
    }
} */
class Solution {
    public static void removeLoop(Node head) {
        // code here
        Node slow=head,fast=head;
        boolean fl=true;
        while(fast!=null && fast.next!=null) {
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                fl=false;
                break;
            }
        }
        if(fl)
            return;
        slow=head;
        if(slow!=fast){
            while(slow.next!=fast.next) {
                slow=slow.next;
                fast=fast.next;
            }
            fast.next=null;
        }
        else {
            while(fast.next!=head)
                fast=fast.next;
            fast.next=null;
        }
    }
}