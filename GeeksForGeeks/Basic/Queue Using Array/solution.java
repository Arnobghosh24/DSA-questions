class myQueue {

    // Constructor
    int arr[];
    int fr,cap,sz;
    public myQueue(int n) {
        // Define Data Structures
        arr= new int[n];
        cap=n;
        fr=0;
        sz=0;
    }

    public boolean isEmpty() {
        // Check if queue is empty
        return(sz==0);
    }

    public boolean isFull() {
        // Check if queue is full
        return(sz==cap);
        
    }

    public void enqueue(int x) {
        // Enqueue
        if(isFull())
            return;
        int n=(fr+sz)%cap;
        arr[n]=x;
        sz++;
        
    }

    public void dequeue() {
        // Dequeue
        if(isEmpty())
            return;
        sz--;
        fr=(fr+1)%cap;
    }

    public int getFront() {
        // Get front element
        if(isEmpty())
            return(-1);
        return(arr[fr]);
    }

    public int getRear() {
        // Get last element
        if(isEmpty())
            return(-1);
        return(arr[(fr+sz-1)%cap]);
    }
}
