package Queue.UsingArrays;

public class QueueA {
    static class QueueB{
        static int arr[];
        static int size;
        static int rear;

        public QueueB(int n){
            arr = new int[n];
            QueueB.size = n;
            QueueB.rear = -1;
        }

        // checking Queue is empty
        public boolean isEmpty(){
            return QueueB.rear == -1;
        }

        // checking queue is full
        public boolean isFull(){
            return QueueB.rear == QueueB.size-1;
        }

        // add in a Queue
        public void add(int data){
            if (isFull()) {
                System.out.println("Queue is full can't add more elements");
                return;
            }
            QueueB.rear += 1;
            QueueB.arr[QueueB.rear] = data;
        }

        //remove from a queue
        public int remove(){
            if(isEmpty()){
                return -1;
            }
            int front = arr[0];
            for(int i=0 ;i<rear ;i++){
                arr[i] = arr[i+1];
            }
            rear--;
            return front;
        }

        // peek in queue
        public int peek(){
            if(isEmpty()){
                return -1;
            }
            return arr[0];
        }

        // display queue
        public void display(){
            for(int i=0 ;i<QueueB.size ;i++){
                System.out.print(QueueB.arr[i] + ", ");
            }
        }
    }

}
