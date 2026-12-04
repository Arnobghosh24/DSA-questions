/*  Structure of Linked List Node
class Node
{
    int data;
    Node next;
    Node(int d) {
        data = d;
        next = null;
    }
} */

class Solution {
    Node sortedMerge(Node a, Node b) {
        // code here
        if(a==null)
            return(b);
        if(b==null)
            return(a);
        Node tail,head;
        if(b.data>a.data){
            head=a;
            tail=a;
            a=a.next;
        }
        else{
            head=b;
            tail=b;
            b=b.next;
        }
        while(a!=null &&b!=null){
            if(a.data>b.data){
                tail.next=b;
                tail=b;
                b=b.next;
            }
            else{
                tail.next=a;
                tail=a;
                a=a.next;
            }
        }
        if(a==null)
            tail.next=b;
        else
            tail.next=a;
        return(head);
        
    }
}