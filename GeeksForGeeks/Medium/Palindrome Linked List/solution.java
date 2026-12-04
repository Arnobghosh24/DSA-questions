/*
class Node {
    int data;
    Node next;

    Node(int d) {
        data = d;
        next = null;
    }
}*/

class Solution {
    public boolean isPalindrome(Node head) {
        // code here
        if(head.next==null) 
            return(true);
        Node mid=head,curr=head;
        while(curr.next!=null && curr.next.next!=null){
            mid=mid.next;
            curr=curr.next.next;
        }
        curr=mid.next;
        Node prev=null;
        while(curr!=null){
            Node next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        mid=prev;
        curr=head;
        Node temp=head;
        while(mid!=null){
            
            if(curr.data!=mid.data)
                return(false);
            mid=mid.next;
            curr=curr.next;
        }
        return(true);
    }
}