package misc;

import java.util.HashMap;

/**
 * @author sarvo on 2/21/21.
 * <p>
 * Design a data structure that follows the constraints of a Least Recently Used (LRU) cache.
 * <p>
 * Implement the LRUCache class:
 * <p>
 * LRUCache(int capacity) Initialize the LRU cache with positive size capacity.
 * int get(int key) Return the value of the key if the key exists, otherwise return -1.
 * void put(int key, int value) Update the value of the key if the key exists. Otherwise,
 * add the key-value pair to the cache. If the number of keys exceeds the capacity from this operation, evict the least recently used key.
 * <p>
 * Follow up:
 * Could you do get and put in O(1) time complexity?
 */

class CacheNode {
    int key;
    int value;
    CacheNode next;
    CacheNode prev;

    public CacheNode(int key, int value) {
        this.key = key;
        this.value = value;
    }
}

/**
 * Least recently used key is set at the head.
 *
 *   prev -> node -> next
 */
public class LRUCache {
    int capacity;
    HashMap<Integer, CacheNode> map = new HashMap<>();
    CacheNode head = null;
    CacheNode tail = null;

    public LRUCache(int capacity) {
        this.capacity = capacity;
    }

    public int get(int key) {
        if (map.containsKey(key)) {
            CacheNode node = map.get(key);
            remove(node);
            setHead(node);
            return node.value;
        }

        return -1;
    }

    public void put(int key, int value) {
        if (map.containsKey(key)) {
            CacheNode old = map.get(key);
            old.value = value;
            remove(old);
            setHead(old);
        } else {
            CacheNode created = new CacheNode(key, value);
            if (map.size() >= capacity) {
                map.remove(tail.key);
                remove(tail);
            }
            setHead(created);

            map.put(key, created);
        }
    }

    private void remove(CacheNode node) {
        if (node.prev != null) {
            node.prev.next = node.next;
        } else {
            // next node becomes new head
            head = node.next;
        }

        if (node.next != null) {
            node.next.prev = node.prev;
        } else {
            // prev node becomes new tail.
            tail = node.prev;
        }
    }

    /**
     * Move recently accessed node to the head.
     */
    private void setHead(CacheNode node) {
        node.next = head;
        node.prev = null;

        if (head != null) {
            head.prev = node;
        }

        head = node;

        if (tail == null) {
            tail = head;
        }
    }

    private void print(LRUCache cache) {
        CacheNode temp = cache.head;
        while (temp != null) {
            System.out.print(temp.value + "->");
            temp = temp.next;
        }
        System.out.println("");
    }

    public static void main(String[] args) {
        LRUCache lruCache = new LRUCache(5);
        lruCache.put(1, 1);
        lruCache.print(lruCache);

        lruCache.put(2, 2);
        lruCache.print(lruCache);

        lruCache.put(3, 3);
        lruCache.print(lruCache);

        lruCache.put(4, 4);
        lruCache.print(lruCache);

        lruCache.put(5, 5);
        lruCache.print(lruCache);

        lruCache.get(1);
        lruCache.print(lruCache);

        lruCache.get(3);
        lruCache.print(lruCache);

        lruCache.put(1, 0);
        lruCache.print(lruCache);

        lruCache.put(6, 6);
        lruCache.print(lruCache);

        lruCache.put(7, 7);
        lruCache.print(lruCache);

        lruCache.get(4);
        lruCache.print(lruCache);
    }
}
