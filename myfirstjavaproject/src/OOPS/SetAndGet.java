package OOPS;

public class SetAndGet {
    public static void main(String args[]){
        Car c1=new Car();
        c1.setSeat(5);
        System.out.println(c1.seats);
        System.out.println(c1.getSeat());
        System.out.println(c1.getColour());
        c1.setColour("Black");
        System.out.println(c1.getColour());
        System.out.println(c1.getEngine());
        c1.setEngine("DenHawk");
        System.out.println(c1.getEngine());
        
    }
}
class Car{
    int seats;
    String colour;
    private String engine;

    void setEngine(String engine){
        this.engine = engine;
    }

    String getEngine(){
        return this.engine;
    }

    void setSeat(int seat){
        this.seats = seat;
    }
    void setColour(String colour){
        this.colour = colour;
    }
    int getSeat(){
        return this.seats;
    }

    String getColour(){
        return this.colour;
    }
}
