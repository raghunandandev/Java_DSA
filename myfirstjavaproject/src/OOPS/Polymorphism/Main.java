package OOPS.Polymorphism;

public class Main {
    public static void main(String[] args) {
        Shape sp = new Shape();
        sp.area();

        Square sq = new Square();
        sq.area();

        // Overriding occurs mainly when reference variable is mainly of parent type
        // and method to be called depend on subclass object

        Shape sq2 = new Square();
        // parent class method is called but as the object is of child type 
        // so parent class method that is overridden in child class will be called at runtime 
        // this method call is called as dynamic method dispatch

        sq2.area();

        // Every class inherits the object class
        // hence we can override the object class methods such as 
        // toString() hashCode() finalize()

        System.out.println(sq2.toString());
        
        // public String toString() {
        //     return getClass().getName() + "@" + Integer.toHexString(hashCode());
        // }


        // What if we override toString method of object class
        System.out.println(sq2.toString());

        Shape sp2 = new Square();
        sp2.shape();

    }
}
