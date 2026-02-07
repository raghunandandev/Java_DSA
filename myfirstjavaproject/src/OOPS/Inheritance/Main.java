package OOPS.Inheritance;

public class Main {
    public static void main(String[] args) {
        BoxWeight box1 = new BoxWeight(12,2,3,23,56);
        System.out.println(box1.wt);

        // passing object as argument to the constructor
        Box obj = new BoxWeight(box1);

        System.out.println(obj.ht);
        System.out.println(obj.wd);
        System.out.println(obj.ln);
        System.out.println(obj.wt);
        System.out.println(obj.wt);

        Box box2 = new BoxWeight(12,32,43,12);
       // BoxWeight box2 = new BoxWeight(12,32,43,12);
        // here the reference variable is of the Box type and the object is of BoxWeight type
        // so what does it really mean ?
        // it means that the type of reference determines what values can be accessed 
        // and which values can be accessed is determined by object type

        System.out.println(box2.ht);
        System.out.println(box2.wd);
        System.out.println(box2.ln);
        System.out.println(box2.wt);

        // what if I make the reference variable of chilt type and the object is of type parenet

        //BoxWeight box3 = new Box(12,34,54,23);
        // a child class can have access to parent class variable
        // but parent class have no access to the child class variables


        BoxPrice prObj = new BoxPrice(21,23,54,67,89,234);

        System.out.println(prObj.wt);

    }
}
