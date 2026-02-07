package PriorityQueues;

import java.util.Comparator;
import java.util.PriorityQueue;

public class Main {
    public static void main(String[] args) {
        // PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
        // pq.add(21);
        // pq.add(30);
        // pq.add(1);
        // pq.add(10);
        // pq.add(13);

        // while(!pq.isEmpty()){
        //     System.out.println(pq.peek());
        //     pq.remove();
        // }

        PriorityQueue<Student> pq = new PriorityQueue<>(Comparator.reverseOrder() );
        pq.add(new Student("abc", 21));
        pq.add(new Student("plm", 81));
        pq.add(new Student("mnb", 20));
        pq.add(new Student("xyz", 2));

        while(!pq.isEmpty()){
            System.out.println(pq.peek().id+","+pq.peek().name);
            pq.remove();
        }
    }
}
