package design;

import java.util.LinkedHashMap;

class LRUCache {

    private final LinkedHashMap<Integer, Integer> map;

    private final int capacity;

    public LRUCache(int capacity) {

        this.capacity = capacity;
        this.map = new LinkedHashMap<>();
    }

    public int get(int key) {

        if (!map.containsKey(key)) {

            return -1;
        } else {

            // queried remove and add at first
            Integer remove = map.remove(key);
            map.putFirst(key, remove);

            return remove;
        }
    }

    public void put(int key, int value) {

        if (map.containsKey(key)) {

            // if exist remove and updating and add at first
            map.remove(key);
            map.putFirst(key, value);
        } else if (map.size() == capacity) {

            // if full remove old and add
            map.pollLastEntry();
            map.putFirst(key, value);
        } else {

            // if new add at first
            map.putFirst(key, value);
        }
    }

    public static void main(String[] args) {

        LRUCache lRUCache = new LRUCache(2);
        lRUCache.put(1, 1); // cache is {1=1}
        lRUCache.put(2, 2); // cache is {1=1, 2=2}
        lRUCache.get(1);    // return 1
        lRUCache.put(3, 3); // LRU key was 2, evicts key 2, cache is {1=1, 3=3}
        lRUCache.get(2);    // returns -1 (not found)
        lRUCache.put(4, 4); // LRU key was 1, evicts key 1, cache is {4=4, 3=3}
        lRUCache.get(1);    // return -1 (not found)
        lRUCache.get(3);    // return 3
        lRUCache.get(4);    // return 4

    }
}