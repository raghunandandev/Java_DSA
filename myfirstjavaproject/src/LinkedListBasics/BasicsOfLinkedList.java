package LinkedListBasics;

public class BasicsOfLinkedList {

    public static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;
    public int size;

    public BasicsOfLinkedList(){
        this.size=0;
    }

    public void display(){
        if(head == null){
            System.out.println("Linked List is empty!!!");
            return;
        }
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data+"->");
            temp = temp.next;
        }
        System.out.print("null");
    }

    public void addFirst(int data){
        Node newNode = new Node(data);
        size++;

        if(head == null){
            head = tail = newNode;
            return;
        }

        newNode.next = head;
        head = newNode;
    }

    public void addLast(int data){
        Node newNode = new Node(data);
        size++;

        if(head  == null){
            head = tail = newNode;
            return;
        }

        tail.next = newNode;
        tail = newNode;
       
                              
    }
    public void add(int idx,int data){
        if(idx == 0){
            addFirst(data);
            return;
        }
        if(idx > size || idx < 0){
            System.out.println("Enter a index less than size :"+size + " or greater than equal to size of linked list");
            return;
        }
        if(idx == size){
            addLast(data);
            return;
        }
        Node newNode = new Node(data);
        size++;

        int i = 0;
        Node temp = head;
        while(i<idx-1){
            temp = temp.next;
            i++;
        }

        newNode.next = temp.next;
        temp.next = newNode;
    }
    public int removeFirst(){
        if(head == null){
            System.out.println("you are trying to delete from an empty Linked List");
            return Integer.MIN_VALUE;
        }
        int value = head.data;
        head = head.next;
        size--;
        return value;
    
    }
    public int removelast(){
        if(head == null){
            System.out.println("you are trying to delete from an empty Linked List");
            return Integer.MIN_VALUE;
        }
        if(size == 1){
            int value = head.data;
            head = tail = null;
            size--;
            return value;
        }

        Node temp = head;
        while(temp.next.next != null){
            temp=temp.next;
        }

        int value = temp.next.data;
        tail = temp;
        tail.next = null;
        size--;
        return value;
    }

    //Iterative search in a linked list
    public int search(int key){
        if(head == null){
            System.out.println("You are trying to search in empty linked list");
            return -1;
        }
        int idx = 0;
        Node temp = head;
        while(temp != null){
            if(temp.data == key){
                return idx;
            }
            idx++;
            temp=temp.next;
        }
        return -1;
    }

    //recursive search in a linked list
    public int recSearchUtil(int key,int idx,Node temp){
        if(temp == null) {
            return -1;
        }
        if(temp.data == key){
            return idx;
        }
        return recSearchUtil(key, idx+1, temp.next);
    }
    public int recSearch(int key){
        return recSearchUtil(key,0, head);
    }
    public int recSearchUtil2(Node head,int key){
        if(head == null){
            return -1;
        }
        if(head.data == key){
            return 0;
        }
        int idx = recSearchUtil2(head.next, key);
        if(idx == -1){
            return -1;
        }
        return idx + 1;
    }
    public int recSearch2(int key){
        return recSearchUtil2(head,key);
    }

    public void reverse(){
        if(head == null){
            System.out.println("Linked List is empty");
            return;
        }
        Node prev = null;
        Node curr = tail = head ;
        //Node tl = head;
        Node next;

        while(curr != null){
            next = curr.next;//storing the reference of next element of curr
            curr.next = prev;//changing current node reference position
            prev = curr;//shifting prev to next position
            curr = next;//shiftng current to next position
        }
        head = prev;
        //tail = tl;
    }

    public int removeNthFromEnd(int n){
        if(head==null){
            System.out.println("Linked List is Empty");
            return Integer.MIN_VALUE;
        }
        if(n == size){
            int value = head.data;
            head = head.next;
            size--;
            return value;
        }
        int idx=0;
        Node temp=head;
        while (idx < (size-n-1)) {
            temp = temp.next;
            idx++;
        }
        int value = temp.next.data;
        temp.next=temp.next.next;
        size--;
        return value;
    }
    public Node getMid(Node head){
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    public boolean palindrome(){
        if(head == null || head.next == null){
            return true;
        }
        Node mid = getMid(head);
        //REversing the second half of the linked list
        Node curr = mid;
        Node prev = null;
        Node next;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        Node left = head;
        Node right = prev;

        while(right != null){
            if(left.data != right.data){
                return false;
            }
            left = left.next;
            right = right.next;
        }
        return true;
    }

    public boolean detectLoop(){
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast){
                return true;
            }
        }
        return false;
    }
     












    // public static void main(String[] args) {
    //     BasicsOfLinkedList ll = new BasicsOfLinkedList();
    //     ll.addFirst(5);
    //     ll.addFirst(4);
    //     ll.addFirst(3);
    //     ll.addFirst(2);
    //     ll.addFirst(1);
    //     System.out.println(ll.size);
    //      ll.display();

    // }
}
