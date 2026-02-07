package OOPS.Interfaces;

public class Car implements Brake,Engine,Media {

    @Override
    public void brake() {
        System.out.println("Brakes applied normally");
        
    }

    @Override
    public void start() {
        System.out.println("Engine start normally");
        
    }

    @Override
    public void acc() {
        System.out.println("Engine accelerates normally");
        
    }

    @Override
    public void stop() {
        System.out.println("Engine stops normally");
        
    }
    
    
}
