package Queue.UsingArrays;

import Queue.UsingArrays.CircularQueue.QueueCir;

public class MainCir {
    public static void main(String[] args) {
        QueueCir qc = new QueueCir(5);
        qc.add(1);
        qc.add(2);
        qc.add(3);
        qc.add(4);
        qc.add(5);

        System.out.println(qc.peek());
        

    }
}
