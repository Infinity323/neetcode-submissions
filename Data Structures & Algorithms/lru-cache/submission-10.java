class LRUCache {

    Map<Integer, Node> lookup = new HashMap<>();
    int capacity;
    Node head;
    Node tail;

    LRUCache(int capacity) {
        this.capacity = capacity;
    }

    public int get(int key) {
        if (lookup.containsKey(key)) {
            Node existingNode = lookup.get(key);
            remove(existingNode);
            insert(existingNode);
            return existingNode.val;
        }
        return -1;
    }

    public void put(int key, int value) {
        if (lookup.containsKey(key)) {
            remove(lookup.get(key));
        }
        Node newNode = new Node(key, value);
        insert(newNode);
        if (lookup.size() > capacity) {
            // lookup.remove(this.head.key);
            remove(this.head);
        }
    }

    void insert(Node node) {
        lookup.put(node.key, node);
        if (this.head == null) {
            this.head = node;
            this.tail = node;
        } else {
            this.tail.next = node;
            node.prev = this.tail;
            this.tail = node;
        }
    }

    void remove(Node node) {
        if (node.prev != null) {
            node.prev.next = node.next;
        } else {
            this.head = node.next;
        }
        if (node.next != null) {
            node.next.prev = node.prev;
        } else {
            this.tail = node.prev;
        }
        node.next = null;
        node.prev = null;
        lookup.remove(node.key);
    }
}

class Node {
    int key;
    int val;
    Node prev;
    Node next;

    public Node(int key, int val) {
        this.key = key;
        this.val = val;
        this.prev = null;
        this.next = null;
    }
}