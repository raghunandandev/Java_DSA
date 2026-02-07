package LinkedListBasics;

public class LinkedListD {
    public static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }

    public static Node head;
    public static Node tail;
    public static int size;
    
    public void printLL(){
        if(head==null){
            System.out.println("LinkedList is empty !!!!!!!!!!!!!");
            return;
        }
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" -> ");
            temp=temp.next;
        }
        System.out.println("null");
    }

    public void addFirst(int data){
        //creating a newNode
        Node newNode = new Node(data);
        size++;
        if(head==null){
            head=tail=newNode;
            return;
        }
        //linking newNode's next to the head
        newNode.next=head;

        //pointing head to the newNode
        head=newNode;
    }

    public void addLast(int data){
        //creating a newNode
        Node newNode = new Node(data);
        size++;
        if(head == null){
            head=tail=newNode;
            return;
        }
        //linking tail's next to the newNode
        tail.next = newNode;

        //pointing tail to the newNode
        tail=newNode;
    }
    
    public void add( int idx , int data ){
        if(idx == 0){
            addFirst(data);
            return;
        }
        //create a newNode
        Node newNode = new Node(data);
        size++;
        Node temp = head ;
        int i=0;
        while(i < idx-1){
            temp=temp.next;
            i++;
        }
        //after this while loop we are at 1 index less than idx i.e. i=idx - 1 
        //temp is before idx
        // adding a newNode int the middle of temp and temp.next
        newNode.next = temp.next;
        temp.next = newNode;
    }

    public int removeFirst(){
        if(size == 0){
            System.out.println("Linked List is empty !!!!!!!!!!!!!!");
            return Integer.MIN_VALUE;
        }else if(size == 1){
            int val = head.data;
            head=tail=null;
            size=0;
            return val;
        }

        //first store the date at head before deleting the connection

        int val = head.data;
        head = head.next;
        size--;
        return val;
    }

    public int removeLast(){
        if(size == 0){
            System.out.println("LinkedList is empty !!!!!!!!!!!!!!!!");
            return Integer.MIN_VALUE;
        }else if(size == 1){
            int val = head.data;
            head=tail=null;
            size=0;
            return val;
        }
        //prev points at element before the last element after the execution of for loop
        Node prev = head ;
        for(int i=0;i<size-2;i++){
            prev=prev.next;
        }
        int val=prev.next.data;
        prev.next = null;
        tail = prev;
        size--;
        return val;

    }

    public static void main(String args[]){
        LinkedListD ll = new LinkedListD();
        
        //adding some elements to the linkedList
        ll.addFirst(5);
        ll.addFirst(4);
        ll.addFirst(3);
        ll.addFirst(2);
        ll.addFirst(1);
        ll.addLast(6);
        ll.addLast(7);
        ll.addLast(8);

        // adding some value in the middle of the LinkedList

        ll.add(4,10);
        ll.add(0,100);

        //printing LinkedList
        ll.printLL();

        //removeFirst operation on LinkedList
        System.out.println("First removed element from linkedlist is "+ll.removeFirst());

        //removeLast operation on LinkedList
        System.out.println("Last removed element from linkedlist is "+ll.removeLast());

        //printing the linkedlist after removing elements from it 
        ll.printLL();

        //printing size of linked list
        System.out.println("Size of Linked List is "+size);
    }
}
