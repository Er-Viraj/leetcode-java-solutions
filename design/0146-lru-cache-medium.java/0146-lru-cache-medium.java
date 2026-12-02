/**
 * LeetCode 146 - LRU Cache (Medium)
 * Day 20 - Design
 *
 * Problem: Design a cache with a fixed capacity supporting get(key)
 * (return the value, or -1 if absent) and put(key, value) (insert or
 * update; if that pushes the cache past capacity, evict the least
 * recently used entry). A get counts as a use. Both operations must
 * run in O(1) average time.
 * Example: capacity 2; put(1, 1), put(2, 2), get(1) -> 1,
 * put(3, 3) evicts key 2, get(2) -> -1, put(4, 4) evicts key 1,
 * get(1) -> -1, get(3) -> 3, get(4) -> 4
 *
 * Approach: No single structure does both jobs. A HashMap finds any
 * key in O(1) but has no order; a doubly linked list keeps recency
 * order and can move a node in O(1) once you hold it, but finding
 * the node is O(n). Pair them: the map points at list nodes, the
 * list orders them most-recent-first. Sentinel head and tail nodes
 * that always exist mean every real node has a non-null prev and
 * next, so unlink and insert have no end-of-list special cases.
 * get: look the node up, move it to the front, return its value.
 * put: if the key exists, update its value and move it to the front;
 * otherwise, if full, drop the node just before the tail (the least
 * recently used) and its map entry, then insert the new node at the
 * front. Each node stores its own key so eviction knows which map
 * entry to delete.
 *
 * Time: O(1) per operation | Space: O(capacity)
 */
import java.util.HashMap;
import java.util.Map;

class LRUCache {
    private static class Node {
        int key;
        int value;
        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int capacity;
    private final Map<Integer, Node> cache = new HashMap<>();
    // Sentinels: head.next is the most recent, tail.prev the least recent.
    private final Node head = new Node(0, 0);
    private final Node tail = new Node(0, 0);

    public LRUCache(int capacity) {
        this.capacity = capacity;
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        Node node = cache.get(key);
        if (node == null) {
            return -1;
        }
        moveToFront(node);
        return node.value;
    }

    public void put(int key, int value) {
        Node node = cache.get(key);
        if (node != null) {
            node.value = value;
            moveToFront(node);
            return;
        }
        if (cache.size() == capacity) {
            // Evict the least recently used node, just before the tail.
            Node lru = tail.prev;
            remove(lru);
            cache.remove(lru.key);
        }
        Node fresh = new Node(key, value);
        cache.put(key, fresh);
        addToFront(fresh);
    }

    private void moveToFront(Node node) {
        remove(node);
        addToFront(node);
    }

    private void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void addToFront(Node node) {
        node.prev = head;
        node.next = head.next;
        head.next.prev = node;
        head.next = node;
    }
}
