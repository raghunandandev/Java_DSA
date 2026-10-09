package LinkedListBasics.LLRevision;
public class LinkedList {
    static class Node {
        int val;
        Node next;

        public Node(int val) {
            this.val = val;
            this.next = null;
        }

    }

    private Node head;
    private Node tail;

    public void addLast(int val) {
        Node newNode = new Node(val);
        if(head == null) {
            head = tail = newNode;
            System.out.println("Added : Node : value : " + val);
            return;
        }
        tail.next = newNode;
        tail = newNode;
        System.out.println("Added : Node : value : "+val);
    }
    public void addFirst(int val) {
        Node newNode = new Node(val);
        if(head == null) {
            head = tail = newNode;
            System.out.println("Added : Node : value : " + val);
            return;
        }

        newNode.next = head;
        head = newNode;
        System.out.println("Added : Node : value : " + val);
        return;
    }
    public void add(int idx, int val) {
        if(idx == 0) {
            addFirst(val);
            return;
        }
        Node newNode = new Node(val);
        int i = 0;
        Node curr = head;

        while(i < idx-1) {
            curr = curr.next;
            i++;
        }

        newNode.next = curr.next;
        curr.next = newNode;
    }
    public void reverse() {
        Node curr = tail = head;
        Node prev = null;
        Node next;

        while(curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        head = prev;
    }
    public int size() {
        Node curr = head;
        int count = 0;
        while(curr != null) {
            count++;
            curr = curr.next;
        }
        return count;
    }
    public void print() {
        if(head == null) {
            System.out.println("LinkedList is empty...");
        }
        Node curr = head;
       
        while (curr != null) {
            System.out.print(curr.val +" -> ");
            curr = curr.next;
        }
        System.out.print("null");
        System.out.println();
    }

}