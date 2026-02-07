package PriorityQueues;

public class HeapMain {
    public static void main(String[] args) {
        Heap heap = new Heap();
        heap.add(90);
        heap.add(77);
        heap.add(88);
        heap.add(11);
        heap.add(1);
        //System.out.println(heap.peek());

        //System.out.println("removed :"+ heap.remove());
        heap.heapSort();
    }
}
