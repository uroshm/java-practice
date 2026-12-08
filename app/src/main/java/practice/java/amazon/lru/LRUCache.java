package practice.java.amazon.lru;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

public class LRUCache {
    private final int capacity;
    private Node head;
    private Node tail;
    private final ReentrantLock lock = new ReentrantLock();

    private final Map<Integer, Node> map = new HashMap<>();

    public LRUCache(int capacity) {
        if (capacity <= 0)
            throw new IllegalArgumentException("Capacity must be an int greater than 0.");
        this.capacity = capacity;

        head = new Node(0, 0);
        tail = new Node(0, 0);
        head.next = tail;
        tail.prev = head;
    }

    public Integer get(int key) {
        lock.lock();
        try {
            var node = map.get(key);
            if (node != null) {
                removeNode(node);
                moveNodeToHead(node);
                return node.val;
            } else {
                return null;
            }
        } finally {
            lock.unlock();
        }
    }

    public void put(int key, int value) {
        lock.lock();
        try {
            var node = map.get(key);
            if (node != null) {
                node.val = value;
                removeNode(node);
                moveNodeToHead(node);
            } else {
                var newNode = new Node(key, value);
                map.put(key, newNode);
                moveNodeToHead(newNode);

                if (map.size() > capacity) {
                    var leastRecentlyUsed = tail.prev;
                    removeNode(leastRecentlyUsed);
                    map.remove(leastRecentlyUsed.key);
                }
            }
        } finally {
            lock.unlock();
        }
    }

    private void removeNode(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void moveNodeToHead(Node node) {
        node.next = head.next;
        head.next.prev = node;
        head.next = node;
        node.prev = head;
    }

}

class Node {
    Integer key;
    Integer val = null;

    public Node(int key, int val) {
        this.key = key;
        this.val = val;
    }

    Node prev;
    Node next;

}
