package OOPS;

public class AbstractClass {
    public static void main(String args[]){
        Car obj = new Tata();
        obj.start();
    }
}

abstract class Car{
    // Car(){
    //     System.out.println("Constructor called");
    // }
    public abstract void start();
}

class Tata extends Car{
    // Tata(){
    //     System.out.println("Tata Called");
    // }

    @Override public void start(){
        System.out.println("Automatic Start");
    }
}
