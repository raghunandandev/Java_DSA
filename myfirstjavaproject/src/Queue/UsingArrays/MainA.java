package Queue.UsingArrays;

import Queue.UsingArrays.QueueA.QueueB;

public class MainA {
    public static void main(String[] args) {
        QueueB q = new QueueB(5);
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        System.out.println(q.peek());
        System.out.println(q.remove());
        q.add(1);
        q.add(6);
        q.display();
    }
}
