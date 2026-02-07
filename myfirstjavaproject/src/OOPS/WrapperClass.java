package OOPS;

public class WrapperClass {
    public static void main(String[] args) {
        //wrapper class allow us to use primitive datatype as object

        //autoboxing-> primitive to object
        int a = 34;
        
        Integer first = Integer.valueOf(a);
        if(first instanceof Integer){
            System.out.println("First is an object of Integer class");
            System.out.println(first);
        }
        
        //unboxing -> object to primitive
        Integer b = 34;
        int primb=b.intValue();

        System.out.println(primb);
        
    }
}
