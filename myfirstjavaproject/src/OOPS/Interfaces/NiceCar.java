package OOPS.Interfaces;

public class NiceCar {
    private Engine engine;
    private MediaPlayer player = new MediaPlayer();
    private PowerBrake brake = new PowerBrake();

    public NiceCar(){
        engine = new PowerEngine();
    }
    public NiceCar(Engine engObj){
        this.engine = engObj;
    }

    public void start(){
        engine.start();
    }
    public void stop(){
        engine.stop();
    }
    public void acc(){
        engine.acc();
    }

    public void startMusic(){
        player.start();
    }
    public void stopMusic(){
        player.stop();
    }

    public void brake(){
        brake.brake();
    }

    public void upgradeEngine(Engine engObj){
        this.engine=engObj;
        System.out.println("Engine upgraded.........");
    }
}
