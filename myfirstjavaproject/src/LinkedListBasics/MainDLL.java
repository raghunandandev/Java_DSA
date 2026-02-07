package LinkedListBasics;

public class MainDLL {
    public static void main(String[] args) {
        DoublyLL ll = new DoublyLL();
        ll.addFirst(5);
        ll.addFirst(4);
        ll.addFirst(3);
        ll.addFirst(2);
        ll.addFirst(1);

        ll.addFirst(9);
        ll.addFirst(10);
        int value = ll.removeFirst();
        System.out.println(value+" "+ ll.removeFirst());
        ll.reverse();
        ll.reverse();
        ll.addLast(6);
        ll.addLast(7);
        ll.insert(32,5);
        ll.display();
    }
}
