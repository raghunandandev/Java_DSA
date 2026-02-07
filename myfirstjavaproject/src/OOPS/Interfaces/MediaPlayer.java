package OOPS.Interfaces;

public class MediaPlayer implements Media {
    @Override
    public void start(){
        System.out.println("Media player starts");
    }

    @Override
    public void stop(){
        System.out.println("Media Player stops");
    }
    
}
