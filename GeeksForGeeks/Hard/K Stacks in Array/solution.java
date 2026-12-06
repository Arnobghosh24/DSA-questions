class kStacks {

    // main array to store elements
    private int[] arr;
    int top[],next[];
    int n,k,free;

    public kStacks(int n, int k) {
        // initialize data structures for k stacks
        this.n=n;
        this.k=k;
        free=0;
        top=new int[k];
        arr=new int[n];
        next=new int[n];
        for(int i=0;i<k;i++)
            top[i]=-1;
        for(int i=0;i<n-1;i++)
            next[i]=i+1;
        next[n-1]=-1;
        
    }

    public void push(int x, int i) {
        // push element x into stack i
        if(free==-1)    
            return;
        int index=free;
        free=next[free];
        arr[index]=x;
        next[index]=top[i];
        top[i]=index;
    }

    public int pop(int i) {
        // pop element from stack i
        if(top[i]==-1)
            return(-1);
        int index=top[i];
        top[i]=next[index];
        next[index]=free;
        free=index;
        return(arr[index]);
    }
}