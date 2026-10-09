package LinkedListBasics.LLRevision;

public class DoublyMain {
    public static void main(String[] args) {
        DoublyLL dll = new DoublyLL();

        dll.addFirst(20);
        dll.addFirst(30);

        dll.addFirst(40);
        dll.addFirst(50);
        dll.print();
        //dll.removeFirst();
       // dll.removeLast();
       dll.remove(100);
        dll.remove(50);
        dll.remove(30);
        dll.remove(20);
        dll.remove(40);
        dll.remove(20);
        
        dll.print();
    }
}
