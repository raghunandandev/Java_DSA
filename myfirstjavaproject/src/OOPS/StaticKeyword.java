package OOPS;

import OOPS2.*;

public class StaticKeyword {
    public static void main(String[] args) {
        Human hm1 = new Human("Aman",23,34343,165);
        System.out.println("Total population is :"+Human.population);

        Human hm2 = new Human("Aman",23,34343,165);
        Human hm3 = new Human("Aman",23,34343,165);
        Human hm4 = new Human("Aman",23,34343,165);
        System.out.println("Total population is :"+Human.population);

        Human hm5 = new Human("Aman",23,34343,165);
        System.out.println("Total population is :"+Human.population);


        StaticDemo obj = new StaticDemo();
        obj.fun();
        //obj.greeting();//using the obj with static is not preffered even though it is working 
        //since a static member is same for all other instances

        StaticDemo.greeting();//you should call the static members with class name

        StaticBlock sbObj1 = new StaticBlock();
        System.out.println(StaticBlock.a+" "+StaticBlock.b);
        
        StaticBlock.a += 4;
        StaticBlock sbObj2 = new StaticBlock();
        System.out.println(StaticBlock.a+" "+StaticBlock.b);
    }
}

class StaticBlock{
    static int a;
    static int b;

    static{//Static block is called only once when the first object is created
        System.out.println("Calling static block");
        a=3;
        b=2;
    }
}


class StaticDemo{
    public static void greeting(){
        System.out.println("Hello greeting!!!!!!");
        //fun();//this is showing error because you are calling a function 
        //which is pendent on object from a function which is independent of objects

        //now in order to use a non static member in a static member 
        //you can create the instance of that class for that non static member in a static member

        StaticDemo nsObj = new StaticDemo();
        nsObj.fun();
    }

    public void fun(){
        System.out.println("Hello fun!!!!!");
        //greeting();//you can call a static member from a non static member
        //but the reverse is not true
    }
}
