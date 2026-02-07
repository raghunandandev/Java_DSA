package OOPS.Interfaces;

public class MainNew {
    public static void main(String[] args) {
        NiceCar car1 = new NiceCar();
        car1.start();
        car1.startMusic();

        car1.upgradeEngine(new ElectricEngine());
        car1.start();
        car1.acc();

        car1.brake();
        car1.stopMusic();

        car1.stop();
        
    }
}
