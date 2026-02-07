package LinkedListBasics;

public class CircularLL {
    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data = data;
        }
    }

    public static Node head;
    public static Node tail;
    public static int size;

    //Display circular Linked List
    public void display(){
        if(head == null ){
            System.out.println("CLL is empty");
            return;
        }
        Node temp = head;

        do{
            System.out.print(temp.data+"->");
            temp=temp.next;
        }while(temp != head);
           
        System.out.print(head.data);
    }

    //add in CLL
    public void addFirst(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = tail = newNode;
            return;
        }

        tail.next = newNode;
        newNode.next = head;
        tail = newNode;
        
    }
}
