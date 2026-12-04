class Node{
    int key,value;
    Node prev,next;
    Node(int k,int v){
        key=k;
        value=v;
    }
}

class LRUCache {
    static HashMap<Integer,Node> map= new HashMap<>();
    static int count,cap;
    static Node head,tail;
    
    LRUCache(int cap) {
        // code here
        count=0;
        this.cap=cap;
        head=new Node (0,0);
        tail=new Node (0,0);
        head.next=tail;
        tail.prev=head;
        tail.next=null;
        head.prev=null;
        map.clear();
        
    }
    
    static void delNode(Node node){
        node.next.prev=node.prev;
        node.prev.next=node.next;
    }
    
    static void add_to_head(Node node){
        node.next=head.next;
        node.prev=head;
        node.next.prev=node;
        node.prev.next=node;
    }

    public static int get(int key) {
        //  code here
        if(map.get(key)!=null){
            Node node=map.get(key);
            int result=node.value;
            delNode(node);
            add_to_head(node);
            return(result);
        }
        return(-1);
        
    }

        
    public static void put(int key, int value) {
        //  code here
        if(map.get(key)!=null){
            Node node=map.get(key);
            node.value=value;
            delNode(node);
            add_to_head(node);
        }
        else{
            Node node = new Node(key,value);
            map.put(key,node);
            if(count<cap){
                count++;
                add_to_head(node);
            }
            else{
                map.remove(tail.prev.key);
                delNode(tail.prev);
                add_to_head(node);
            }
            
            
            
            
            
        }
        
    }
}