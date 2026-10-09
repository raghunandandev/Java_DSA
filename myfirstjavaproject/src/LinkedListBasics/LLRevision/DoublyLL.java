package LinkedListBasics.LLRevision;

public class DoublyLL {
    static class Node {
        int val;
        Node next;
        Node prev;

        public Node(int val) {
            this.val = val;
        }
    }

    private Node head;
    private Node tail;

    public void addFirst(int val) {
        Node newNode = new Node(val);

        if(head == null) {
            head = tail = newNode;
            return;
        }

        newNode.next = head;
        head.prev = newNode;

        head = newNode;
    }

    public void addLast(int val) {
        Node newNode = new Node(val);
        if(head == null) {
            head = tail = newNode;
            return;
        }

        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
    }
    public void removeFirst() {
        if(head == null) {
            System.out.println("Empty DLL");
            return;
        }
        if(head == tail) {
            System.out.println("Deleted : " + head.val);
            head = tail = null;

            return;
        }
        System.out.println("Deleted : " + head.val);
        head = head.next;
        head.prev = null;
    }
    public void removeLast() {
        if (head == null) {
            System.out.println("Empty DLL");
            return;
        }
        if (head == tail) {
            System.out.println("Deleted : " + head.val);
            head = tail = null;

            return;
        }
        System.out.println("Deleted : " + tail.val);
        tail = tail.prev;
        tail.next = null;
    }

    public void remove(int val) {
        if(head == null) {
            System.out.println("Empty DLL");
            return;
        }
        if(head == tail) {
            if(head.val == val) {
                System.out.println("Deleted : " + head.val);
                head = tail = null;
            }
            return;
        }

        Node curr = head;

        while(curr != null) {
            if(curr.val == val) {
                if(curr == head) {
                    System.out.println("Deleted : " + head.val);
                    head = head.next;
                    head.prev = null;
                }else if(curr == tail) {
                    System.out.println("Deleted : " + tail.val);
                    tail = tail.prev;
                    tail.next = null;
                }else {
                    System.out.println("Deleted : " + curr.val);
                    curr.prev.next = curr.next;
                    curr.next.prev = curr.prev;
                }
                return;
            }

            curr = curr.next;
        }
        System.out.println(val +" not found!!!");
    }
    public void print() {
        Node curr = head;
        System.out.print("null<->");
        while(curr != null) {
            System.out.print(curr.val +"<->");
            curr = curr.next;
        }
        System.out.print("null");
        System.out.println();
    }
}
