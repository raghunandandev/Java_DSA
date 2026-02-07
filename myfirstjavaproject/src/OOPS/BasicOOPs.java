package OOPS;

import java.lang.reflect.Constructor;

import javax.management.ConstructorParameters;

public class BasicOOPs {
    public static void main(String args[]){
        Pen p1 = new Pen();
        p1.setcolor("Yellow");
        p1.settip(3);
        System.out.println(p1.color);
        System.out.println(p1.tip);
        p1.color="Bhagwa";
        System.out.println(p1.color);

        // Pen p2 ;//declared only but memory is not allocated to it
        // System.out.println(p2.color);
    }
}

class Pen{
    String color;
    int tip;
    
    void setcolor(String newcolor){
        color=newcolor;
    }

    void settip(int newtip){
        tip=newtip;
    }
}
