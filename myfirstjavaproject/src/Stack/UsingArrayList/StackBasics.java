package Stack.UsingArrayList;

import java.util.ArrayList;

import Basicsofjava.Array;

public class StackBasics {
    static class Stack{
        private ArrayList<Integer> list = new ArrayList<>();
        public void display(){
            if(list.size() == 0){
                System.out.println("Empty stack");
                return;
            }
            for(int i=list.size() - 1 ;i>=0;i--){
                System.out.println(list.get(i));
            }
        }
        public void isEmpty(){
            if(list.size() == 0){
                System.out.println("Your stack is empty");
                return;
            }
        }
        public void push(int data){
            list.add(data);
            return;
        }
        public int pop(){
            if(list.size() == 0){
                return -1;
            }
            int val = list.get(list.size()-1);
            list.remove(list.size()-1);
            return val;
            
        }
        public int peek(){
            if(list.size() == 0){
                return -1;

            }
            return 
            list.get(list.size()-1);
        }
    }
    public static void main(String args[]){
        Stack s = new Stack();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);
        s.push(5);
        s.display();
        System.out.println("Element at top :" +s.peek());
        System.out.println("Popped Element is : "+s.pop());
        s.display();
    }
}
