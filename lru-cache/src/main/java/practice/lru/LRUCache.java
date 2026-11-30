package practice.lru;

import java.util.HashMap;

public class LRUCache {

    private final HashMap<String, CacheNode> cache;
    private final int capacity;

    private CacheNode head;
    private CacheNode tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        cache = new HashMap<>(capacity);
    }

    public void put(String key, String value) {
        CacheNode node = cache.get(key);

        if (node != null) {
            node.setValue(value);
            moveToTail(node);
            return;
        }

        if (cache.size() == capacity) {
            cache.remove(head.getKey());
            removeNode();
        }

        node = new CacheNode(key, value);
        cache.put(key, node);
        addToTail(node);
    }

    public String get(String key) {
        CacheNode node = cache.get(key);
        if (node == null) {
            return null;
        }

        moveToTail(node);

        return node.getValue();
    }

    public void clear() {
        cache.clear();
        head = null;
        tail = null;
    }

    private void addToTail(CacheNode node) {
        node.setPrevious(tail);
        node.setNext(null);

        CacheNode oldTail = tail;
        if (tail != null) {
            oldTail.setNext(node);
        } else {
            head = node;
        }

        tail = node;
    }

    private void removeNode() {
        CacheNode newHead = head.getNext();

        //this means cache had only 1 element
        if (newHead == null) {
            tail = null;
            head = null;
            return;
        }

        //cache had 2 or more elements
        newHead.setPrevious(null);
        head = newHead;
    }

    private void moveToTail(CacheNode node) {
        //if node is already tail
        if (tail == node) {
            return;
        }

        CacheNode previous = node.getPrevious();
        CacheNode next = node.getNext();

        // 1. Disconnect the node from its current position
        if (previous != null) {
            previous.setNext(next);
        } else {
            head = next;
        }
        next.setPrevious(previous);

        // 2. Connect the node to the current tail
        tail.setNext(node);
        node.setPrevious(tail);
        node.setNext(null);

        // 3. Update the tail reference
        tail = node;
    }
}
