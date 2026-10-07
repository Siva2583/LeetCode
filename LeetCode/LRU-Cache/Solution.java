1import java.util.*;
2
3class LRUCache extends LinkedHashMap<Integer, Integer> {
4    private int capacity;
5
6    public LRUCache(int capacity) {
7        super(capacity, 0.75f, true);
8        this.capacity = capacity;
9    }
10
11    public int get(int key) {
12        return super.getOrDefault(key, -1);
13    }
14
15    public void put(int key, int value) {
16        super.put(key, value);
17    }
18
19    protected boolean removeEldestEntry(Map.Entry<Integer, Integer> eldest) {
20        return size() > capacity;
21    }
22}