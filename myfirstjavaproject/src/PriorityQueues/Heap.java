package PriorityQueues;

import java.util.ArrayList;

public class Heap {
    private ArrayList<Integer> heap = new ArrayList<>();

    public void add(int data){
        heap.add(data);
        int x = heap.size() - 1;
        int par = (x-1)/2;

        while(heap.get(x) < heap.get(par)){
            //swap
            int temp = heap.get(x);
            heap.set(x,heap.get(par));
            heap.set(par,temp);

            x = par;
            par = (x - 1)/2;
        }
    }
    public int peek(){
        return heap.get(0);
    }

    private void heapify(int idx){
        int minIdx = idx;
        int left = 2*idx + 1;
        int right = 2*idx + 2;

        if(left < heap.size() && heap.get(minIdx) > heap.get(left)){
            minIdx = left;
        }
        if(right < heap.size() && heap.get(minIdx) > heap.get(right)){
            minIdx = right;
        }

        if(idx != minIdx){
            // swap
            int temp = heap.get(idx);
            heap.set(idx, heap.get(minIdx));
            heap.set(minIdx, temp);

            heapify(minIdx);
        }

    }
    public int remove(){
        int data = heap.get(0);

        //swapping the first and last element
        int temp = data;
        heap.set(0,heap.get(heap.size()-1));
        heap.set(heap.size()-1,temp);

        //removing the last element
        heap.remove(heap.size()-1);

        //heapify
        heapify(0);

        return data;
    }

    public void heapifyMax(int i,int size){
        int maxIdx = i;
        int left = 2*i+1;
        int right = 2*i+2;
        
        if(left < size && heap.get(left) > heap.get(maxIdx)){
            maxIdx = left;
        }
        if(right < size && heap.get(right) > heap.get(maxIdx)){
            maxIdx = right;
        }

        if(i != maxIdx){
            int temp = heap.get(i);
            heap.set(i,heap.get(maxIdx));
            heap.set(maxIdx,temp);

            heapifyMax(maxIdx, size);
        }
    }

    public void heapSort(){
        int n = heap.size();
        for(int i=n/2;i>=0;i--){
            heapifyMax(i,n);
        }

        for(int i=n-1;i>0;i--){
            int temp = heap.get(0);
            heap.set(0,heap.get(i));
            heap.set(i,temp);

            heapifyMax(0, i);
        }

        printHeap();
    }

    public void printHeap(){
        for(int ele:heap){
            System.out.println(ele);
        }
    }
    
}
