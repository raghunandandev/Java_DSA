package LinkedListBasics.LLRevision;

public class Main {
    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.addLast(2);
        ll.addLast(4);
        ll.addLast(5);
        ll.addLast(8);
        ll.addLast(7);
        System.out.println("size :"+ll.size());

        // ll.addFirst(2);
        // ll.addFirst(4);
        // ll.addFirst(5);
        // ll.addFirst(8);
        // ll.addFirst(7);
        System.out.println("size :"+ll.size());
        ll.print();
        ll.add(1, 9);
        ll.print();
        System.out.println("size :" + ll.size());
        ll.reverse();
        ll.print();

    }
}
