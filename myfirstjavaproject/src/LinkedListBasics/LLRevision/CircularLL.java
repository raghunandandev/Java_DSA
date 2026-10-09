package LinkedListBasics.LLRevision;

public class CircularLL {
    static class Node {
        int val;
        Node next;
        public Node(int val) {
            this.val = val;
        }
        
    }

    private Node head;
    private Node tail;

    public void addLast(int val) {
        Node newNode = new Node(val);

        if(head == null) {
            head = newNode;
            tail = newNode;
            tail.next = head;
            return;
        }

        

        tail.next = newNode;
        tail = newNode;
        tail.next = head;
    }
    
    public void removeFirst() {
        if(head == null) {
            System.out.println("Empty CLL");
            return;
        }
        if(head == tail) {
            System.out.println("REmoved :"+head.val);
            head = tail = null;
            return;
        }
        System.out.println("Removed : "+head.val);
        head = head.next;
        tail.next = head;
    }
    public void print() {
        if (head == null) {
            System.out.println("Empty list");
            return;
        }
        Node curr = head;

        do{
            System.out.print(curr.val +"->");
            curr = curr.next;

        }while(curr != head);
    }
}
