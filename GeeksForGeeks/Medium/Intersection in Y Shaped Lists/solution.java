/* Structure of a Linked List node
class Node {
    int data;
    Node next;

    Node(int d) {
        data = d;
        next = null;
    }
}*/

class Solution {
    public Node intersectPoint(Node head1, Node head2) {
        // code here
        if(head1==null || head2==null)
            return(null);
        int c1=1,c2=1;
        Node curr=head1;
        while(curr!=null){
            c1++;
            curr=curr.next;
        }
        curr=head2;
        while(curr!=null){
            c2++;
            curr=curr.next;
        }
        if(c1>c2){
            Node curr1=head1;
            for(int i=0;i<c1-c2;i++)
                curr1=curr1.next;
            curr=head2;
            while(curr1!=null && curr!=null){
                if(curr==curr1)
                    return(curr);
                curr1=curr1.next;
                curr=curr.next;
            }
            return(null);
        }
        else{
            Node curr1=head2;
            for(int i=0;i<c2-c1;i++)
                curr1=curr1.next;
            curr=head1;
            while(curr1!=null && curr!=null){
                if(curr==curr1)
                    return(curr);
                curr1=curr1.next;
                curr=curr.next;
            }
            return(null);
        }
    }
}