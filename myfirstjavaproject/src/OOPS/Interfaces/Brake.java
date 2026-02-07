package OOPS.Interfaces;

public interface Brake {
    
    void brake();
    void start();
    abstract void stop();

    static void staticMethod(){
        System.out.println("I am a static method in Brake Interface");
    }
    
}
