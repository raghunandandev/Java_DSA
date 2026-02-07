package LinkedListBasics.Questions;

public class delNAfterMnodes {
    public static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data= data;
            this.next = null;
        }
    }
   
    public static Node skipNode(Node temp,int n){
        if(temp.next == null){
            return null;
        }
        if(n == 1){
            return temp.next;
        }
        return skipNode(temp.next, n-1);
    }
    public static Node shiftNode(Node temp,int m){
        if(m == 1){
            return temp;
        }
        return shiftNode(temp.next, m-1);
    }
    public static Node delNode(Node head,int m,int n){
        Node temp = head;
        while(temp != null){
            temp = shiftNode(temp,m);
            temp.next = skipNode(temp.next,n);
            temp = temp.next;
        }
        return head;
    }

    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);
        head.next.next.next.next.next = new Node(6);
        head.next.next.next.next.next.next = new Node(7);
        head.next.next.next.next.next.next.next = new Node(8);

        Node temp = head;
        while(temp != null){
            System.out.print(temp.data+" ->");
            temp = temp.next;
        }
        System.out.println();

        Node result = delNode(head, 1, 3);

        while(result != null){
            System.out.print(result.data+" ->");
            result = result.next;
        }
    }
}
