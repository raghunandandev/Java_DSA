package OOPS.Polymorphism;

public class Square extends Shape{
    @Override
    public void area(){
        System.out.println("Area of Square is side * side ");
    }
    
    @Override
    public String toString(){
        return ("I am overriding toString method of object class");
    }

    //@Override   
    // we can inherit this shape method of parent class but cannot override it 
    // hence eventhough we have changed the body in child class 
    // but when we call the shape() method output will be of body of parent class
    public static void shape(){
        System.out.println("You are in Square area class");
    }
    // @Override
    // public final void finalArea(){
    //     System.out.println("I am in overrided finalArea method of Square class");
    // }
    //WE cannot override the final declared method of base class

    
}
