// Node class
class Node {
    int data;
    Node next;

    Node(int val) {
        data = val;
        next = null;
    }
}

// Queue class
class myQueue {
    Node tail,head;
    int sz;

    public myQueue() {
        // Initialize your data members
        tail=null;
        head=null;
        sz=0;
        
    }

    public boolean isEmpty() {
        // check if the queue is empty
        return(sz==0);
    }

    public void enqueue(int x) {
        // Adds an element x at the rear of the queue.
        if(tail==null){
            Node node=new Node(x);
            tail=node;
            head=node;
            sz++;
            return;
        }
        Node node=new Node(x);
        tail.next=node;
        tail=node;
        sz++;
    }

    public void dequeue() {
        // Removes the front element of the queue
        if(sz==0)
            return;
        if(sz==1){
            head=null;
            tail=null;
            sz=0;
            return;
        }
        head=head.next;
        sz--;
    }

    public int getFront() {
        // Returns the front element of the queue.
        // If queue is empty, return -1.
        if(sz==0)
            return(-1);
        return(head.data);
    }

    public int size() {
        // Returns the current size of the queue.
        return(sz);
    }
}
