package OOPS.Interfaces;

public interface Engine {
    
    //int price;
    // variables in interface are static and final by default 
    // Therefore it need to be initialised 

    int PRICE=210000;
    void start();//by default it is abstract
    void stop();
    void acc();

}
