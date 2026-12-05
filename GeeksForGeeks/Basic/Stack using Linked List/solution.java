/* Structure of linked list Node
class Node {
    int data;
    Node next;

    Node(int val) {
        data = val;
        next = null;
    }
}*/

class myStack {
    int sz;
    Node head;
    public myStack() {
        // Initialize your data members
        sz=0;
        head=null;
    }

    public boolean isEmpty() {
        // check if the stack is empty
        return(sz==0);
    }

    public void push(int x) {
        // Adds an element x at the rear of the stack.
        Node node=new Node(x);
        node.next=head;
        head=node;
        sz++;
    }

    public void pop() {
        // Removes the front element of the stack.
        if(sz==0)
            return;
        head=head.next;
        sz--;
    }

    public int peek() {
        // Returns the front element of the stack.
        // If stack is empty, return -1.
        if(sz==0)
            return(-1);
        return(head.data);
    }

    public int size() {
        // Returns the current size of the stack.
        return(sz);
    }
}
