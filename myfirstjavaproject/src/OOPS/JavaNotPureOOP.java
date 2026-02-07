package OOPS;

public class JavaNotPureOOP {
    public static void main(String args[]){
        Integer i1 = new Integer(10);
        Integer i2 = new Integer(20);
        Integer k = new Integer(i1.intValue() + i2.intValue());
        System.out.println(k);
        System.out.println(Double.valueOf(8.5) == Double.valueOf(8.5));
        System.out.println(Double.valueOf(8.5));
        System.out.println((8.5) == (8.5));
    }
}
