package LinkedListBasics.LLRevision;

import java.util.HashMap;

public class LRUCache {
    static class Node {
        int key;
        int val;
        Node next;
        Node prev;

        public Node(int key, int val) {
            this.key = key;
            this.val = val;
        }
    }

    private HashMap<Integer, Node> map;
    private Node head;
    private Node tail;
    private int capacity;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        map = new HashMap<>();
        head = new Node(1, 1);
        tail = new Node(2,2);
        head.next = tail;
        tail.prev = head;
    }

    private void removeNode(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void addToFront(Node node) {
        node.next = head.next;
        head.next.prev = node;
        head.next = node;
        node.prev = head;
    }

    public int get(int key) {
        if(!map.containsKey(key)) {
            return -1;
        }

        Node currNode = map.get(key);
        removeNode(currNode);
        addToFront(currNode);

        return currNode.val;
    }

    public void put(int key, int val) {
        if(map.containsKey(key)) {
            Node currNode = map.get(key);
            currNode.val = val;
            removeNode(currNode);
            addToFront(currNode);
            return;
        }else if(capacity > 0) {
            if(capacity != map.size()){
                Node currNode = new Node(key, val);
                map.put(key, currNode);
                addToFront(currNode);
                return;
            }else {
                Node lruNode = tail.prev;
                removeNode(lruNode);
                int lruKey = lruNode.key;
                map.remove(lruKey);

                Node currNode = new Node(key, val);
                map.put(key, currNode);
                addToFront(currNode);
                return;
            }
        }
    }
}
