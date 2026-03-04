package design;

import java.util.HashMap;

public class LRUCache1 {

    // LeetCode: 146. LRU Cache
    // Least Recently Used (LRU) cache.
    static class Node {

        private int key, value;
        private Node prev, next;

        public Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private final HashMap<Integer, Node> map;

    private final Node dummyHead, dummyTail;

    private final int capacity;

    public LRUCache1(int capacity) {

        this.capacity = capacity;
        this.map = new HashMap<>();

        this.dummyHead = new Node(-1, -1);
        this.dummyTail = new Node(-1, -1);

        this.dummyHead.next = dummyTail;
        this.dummyTail.prev = dummyHead;
    }

    public int get(int key) {

        if (!map.containsKey(key)) {

            return -1;
        } else {

            // queried remove and add at first
            Node node = map.get(key);
            removeNode(node);
            insertNodeAtFirst(node);
            return node.value;
        }
    }

    public void put(int key, int value) {

        if (map.containsKey(key)) {

            // if exist remove and updating and add at first
            Node node = map.get(key);
            node.value = value; // object updating

            removeNode(node);
            insertNodeAtFirst(node);
        } else if (map.size() == capacity) {

            // if full remove old and add
            Node prev = dummyTail.prev;
            removeNode(prev);
            map.remove(prev.key);

            Node node = new Node(key, value);
            insertNodeAtFirst(node);
            map.put(key, node);
        } else {

            // if new add at first
            Node node = new Node(key, value);
            insertNodeAtFirst(node);
            map.put(key, node);
        }
    }

    private void removeNode(Node node) {

        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void insertNodeAtFirst(Node node) {

        node.next = dummyHead.next;
        node.prev = dummyHead;

        dummyHead.next.prev = node;
        dummyHead.next = node;
    }

    public static void main(String[] args) {

        LRUCache1 lRUCache1 = new LRUCache1(2);

        lRUCache1.put(1, 1); // cache is {1=1}
        lRUCache1.put(2, 2); // cache is {1=1, 2=2}
        int get = lRUCache1.get(1);// return 1
        System.out.println("get = " + get);
        lRUCache1.put(3, 3); // LRU key was 2, evicts key 2, cache is {1=1, 3=3}
        int get1 = lRUCache1.get(2);// returns -1 (not found)
        System.out.println("get1 = " + get1);
        lRUCache1.put(4, 4); // LRU key was 1, evicts key 1, cache is {4=4, 3=3}
        int get2 = lRUCache1.get(1);// return -1 (not found)
        System.out.println("get2 = " + get2);
        int get3 = lRUCache1.get(3);// return 3
        System.out.println("get3 = " + get3);
        int get5 = lRUCache1.get(4);// return 4
        System.out.println("get5 = " + get5);

    }
}
