package LinkedListBasics;

public class DoublyLL {
    public static class Node{
        int data;
        Node next;
        Node prev;

        public Node(int data){
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }
    public static Node head;
    public static Node tail;
    public static int size;

    //Display Doubly Linked List
    public void display(){
        if(head == null){
            System.out.println("Doubly Linked list is empty");
            return;
        }

        Node temp = head;
        System.out.print("null<=");
        while (temp != null) {
            System.out.print(temp.data+"<=>");
            temp = temp.next;
        }
        System.out.println("null");
    }

    //Add first in Doubly Linked List
    public void addFirst(int data){
        Node newNode = new Node(data);
        size++;
        if(head == null){
            head = tail = newNode;
            return;
        }

        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }
    //Add last in doubly linked list
    public void addLast(int data){
        if(head == null){
            addFirst(data);
            return;
        }
        Node newNode = new Node(data);
        size++;
        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = newNode;
        newNode.prev=temp;

    }
    //remove First in Doubly Linked List
    public int removeFirst(){
        if(head == null){
            System.out.println("Doubly Linked List is empty");
            return Integer.MIN_VALUE;
        }
        if(head.next == null){
            int value = head.data;
            head = tail = null;
            size--;
            return value;
        }
        
        int value = head.data;
        head = head.next;
        head.prev = null;
        size--;
        return value;
    }

    public void insert(int data, int idx){
        if(head == null){
            addFirst(data);
            return;
        }
        Node temp = head;
        int i=0;
        while(i<idx-1){
            temp= temp.next;
            i++;
        }

        Node newNode = new Node(data);
        size++;
        newNode.next = temp.next;
        temp.next=newNode;
        newNode.prev=temp;
        temp.next.prev = newNode;
    }

    //Reverse Doubly Linked List
    public void reverse(){
        if(head == null){
            System.out.println("Doubly Linked List is empty");
            return;
        }
        Node curr = head;
        Node prev = null;
        Node next;

        while(curr != null){
            next = curr.next;
            curr.next = prev;
            curr.prev = next;
            prev = curr;
            curr = next;
        }
        head = prev;
    }


}
