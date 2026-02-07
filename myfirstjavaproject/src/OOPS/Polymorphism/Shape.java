package OOPS.Polymorphism;

public class Shape {
    public void area(){
        System.out.println("I am in Shape class area");
    }

    public static void shape(){   // i'm trying to override it in square class
        System.out.println("You are in shape class");
    }

    public final void finalArea(){
        System.out.println("This is final area in shape class");
    }
}
