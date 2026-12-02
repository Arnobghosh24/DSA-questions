/* Structure of linked list Node
class Node{
    int data;
    Node next;

    Node(int a){
        data = a;
        next = null;
    }
}
*/
class Solution {
    public int getCount(Node head) {
        // code here
        if(head==null)
            return(0);
        int ans=1;
        Node curr=head;
        while(curr.next!=null){
            ans++;
            curr=curr.next;
        }
        return(ans);
    }
}