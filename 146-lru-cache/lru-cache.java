class LRUCache {
    class Node{
        int key;
        int data;
        Node prev;
        Node next;
        Node(int key,int data){
            this.key=key;
            this.data=data;
            this.prev=null;
            this.next=null;
        }
    }
        Node head,tail;
        HashMap<Integer,Node> hm;
        int capacity;
    public LRUCache(int capacity) {
        this.capacity=capacity;
        hm=new HashMap<>();
        head=new Node(-1,-1);
        tail=new Node(-1,-1);
        head.next=tail;
        tail.prev=head;
        
    }
    
    void remove(Node nn){
        nn.prev.next=nn.next;
        nn.next.prev=nn.prev;
    }
    void insert(Node nn){
        nn.next=head.next;
        head.next.prev=nn;
        head.next=nn;
        nn.prev=head;
    }
    public int get(int key) {

        if(!hm.containsKey(key)){
            return -1;
        }
        Node n=hm.get(key);
            remove(n);
            insert(n);
        return n.data; 
    }
    
    public void put(int key, int value) {
        
        if(hm.containsKey(key)){
            Node n=hm.get(key);
            n.data=value;
            remove(n);
            insert(n);
        }else{
            Node nn=new Node(key,value);
            insert(nn);
            hm.put(key,nn);
            if(hm.size()>capacity){
                Node last=tail.prev;
                remove(last);
                hm.remove(last.key);
            }
        }
        }
    }


/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */