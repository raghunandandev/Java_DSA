package OOPS.Interfaces;

public class PowerBrake implements Brake {

    @Override
    public void brake() {
        System.out.println("This car has power Brakes");
        
    }

    @Override
    public void start() {
        System.out.println("Power Brake not applied");
        
    }

    @Override
    public void stop() {
        System.out.println("Power Brake applied");
        
    }
    
    
}
