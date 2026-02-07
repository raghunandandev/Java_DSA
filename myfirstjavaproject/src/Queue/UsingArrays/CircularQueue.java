package Queue.UsingArrays;

public class CircularQueue {
    static class QueueCir {
        static int arr[];
        static int size;
        static int front;
        static int rear;

        public QueueCir(int n){
            arr = new int[n];
            size = n;
            front = -1;
            rear = -1;
        }

        public boolean isEmpty(){
            if(front == -1 && rear == -1) return true;
            return false; 
        }
        public boolean isFull(){
            if((rear + 1)%size == front){
                return true;
            }
            return false;
        }

        public void add(int data){
            if(isFull()){
                System.out.println("Queue is full, can't add more elements");
                return;
            }
            if(front == -1){
                front = 0;
            }

            rear = (rear + 1) % size;
            arr[rear] = data;
        }

        public int remove(){
            if(isEmpty()){
                System.out.println("Queue is empty");
                return -1;
            }
            int val = arr[front];
            if(front == rear){
                rear = front = -1;
            }else{
                front = (front + 1) % size;
            }

            return val;
        }

        public int peek(){
            if(isEmpty()){
                return -1;
            }
            return arr[front];
        }

        

        
    }
}
