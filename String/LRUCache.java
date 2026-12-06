
import java.util.HashMap;

class Node {
    int key;
    int value;
    Node prev;
    Node next;

    Node(int key, int value) {
        this.key = key;
        this.value = value;
    }
}

public class LRUCache {

    int capacity;

    HashMap<Integer, Node> map;

    Node head;
    Node tail;

    LRUCache(int capacity) {

        this.capacity = capacity;

        map = new HashMap<>();

        head = new Node(0, 0);
        tail = new Node(0, 0);

        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {

        if (!map.containsKey(key)) {
            return -1;
        }

        Node node = map.get(key);

        // Remove node from current position
        node.prev.next = node.next;
        node.next.prev = node.prev;

        // Add node after head
        node.next = head.next;
        node.prev = head;

        head.next.prev = node;
        head.next = node;

        return node.value;
    }

    public void put(int key, int value) {

        if (map.containsKey(key)) {

            Node node = map.get(key);

            node.value = value;

            node.prev.next = node.next;
            node.next.prev = node.prev;

            node.next = head.next;
            node.prev = head;

            head.next.prev = node;
            head.next = node;
        }

        else {

            Node node = new Node(key, value);

            map.put(key, node);

            node.next = head.next;
            node.prev = head;

            head.next.prev = node;
            head.next = node;

            if (map.size() > capacity) {

                Node old = tail.prev;

                tail.prev = old.prev;
                old.prev.next = tail;

                map.remove(old.key);
            }
        }
    }

    public static void main(String[] args) {

        LRUCache cache = new LRUCache(2);

        cache.put(1, 10);
        cache.put(2, 20);

        System.out.println(cache.get(1));

        cache.put(3, 30);

        System.out.println(cache.get(2));
        System.out.println(cache.get(3));
    }
}
