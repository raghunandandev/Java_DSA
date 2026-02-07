package LinkedListBasics;

public class Main {
    public static void main(String[] args) {
        BasicsOfLinkedList ll = new BasicsOfLinkedList();
        ll.addFirst(5);
        ll.addFirst(4);
        ll.addFirst(3);
        ll.addFirst(2);
        ll.addFirst(1);
        ll.addLast(6);
        ll.addLast(99);
        ll.add(4,7);
        ll.add(0,11);
        ll.add(8,88);
        ll.add(0,100);
        System.out.println(BasicsOfLinkedList.head.data);
        System.out.println(BasicsOfLinkedList.tail.data);
        System.out.println("size:"+ll.size);
        ll.display();
        System.out.println(ll.removeFirst());
        System.out.println(ll.removeFirst());
        System.out.println("size:"+ll.size);
        ll.display();
        System.out.println(ll.removelast());
        System.out.println(ll.removelast());

        //searching iterative
        System.out.println(ll.search(1));
        //seatching recursive
        System.out.println("recursive : "+ll.recSearch(32));
        //seatching recursive 2
        System.out.println("recursive 2 : "+ll.recSearch2(32));
        //reversing the linkedlist
        System.out.println("Reversing the ll");
        ll.reverse();ll.display();
        ll.reverse();
        System.out.println();
        ll.display();
        System.out.println();
        //removing nth node from end
        System.out.println("Nth from end removed : "+ll.removeNthFromEnd(3));
        //Ckeck palindrome
        //oolean ans = ll.palindrome();
        //System.out.println("Palindrome: "+ans);

        //Detecting loop in linked list
        System.out.println("Loop exist : "+ll.detectLoop());
        System.out.println(BasicsOfLinkedList.head.data);
        System.out.println(BasicsOfLinkedList.tail.data);
        System.out.println("size:"+ll.size);
        ll.display();

    }
}
