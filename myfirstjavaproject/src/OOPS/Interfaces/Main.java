package OOPS.Interfaces;

public class Main {
    public static void main(String args[]){
        //Engine itrfcObj = new Engine() ; we cannot create object of interfaces since they contain 
        // methods of abstract type without any body

        Car car1 = new Car();
        car1.start();
        car1.acc();
        // System.out.println(car1.PRICE);
        // since the PRICE field is static and final it should be called via interface name

        System.out.println(Engine.PRICE);

        Engine refEng = new Car();
        refEng.start();
        refEng.stop();
        // refEng.brake(); // here engine reference can call only those methods which are present in engine interface

        // what if I Create ref of media type 
        Media refMed = new Car();
        refMed.start();
        refMed.stop();
        // in this case the output is absurd as you are starting your music player and engine starts
        // or you are stopping your music player and engine stops working
        // this is the problem assosiated with the interfaces 
        // it does not really care about whether two interfaces are related or not
        // a class can implement multiple interfaces but while overriding the methods 
        // it does not really care about methods i.e. from which interface they are coming from
        
        Brake.staticMethod();//calling a static method method from a brake interface

    }
}
