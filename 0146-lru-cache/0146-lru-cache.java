class LRUCache {
    private static class Node
    {
        int key;
        int val;
        Node prev;
        Node next;
        Node(int key, int val)
        {
            this.key = key;
            this.val = val;
        }
    }
    private final Node head;
    private final Node tail;
    private final int capacity;
    private final Map<Integer, Node> cache;  
    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.cache = new HashMap<>();
        this.head = new Node(-1, -1);
        this.tail = new Node(-1, -1);
        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {
        Node node = cache.get(key);
        if ( node == null) return -1;
        remove(node);
        insertToHead(node);
        return node.val;
    }
    
    public void put(int key, int value) {
        Node node = cache.get(key);
        if ( node != null)
        {
            node.val = value;
            remove(node);
            insertToHead(node);
        }
        else {
            if ( cache.size() == capacity)
            {
                Node lru = tail.prev;
                remove(lru);
                cache.remove(lru.key);
            }
            Node newNode = new Node(key, value);
            insertToHead(newNode);
            cache.put(key, newNode);
        }
    }
    private void remove(Node node)
    {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }
    private void insertToHead ( Node node)
    {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */