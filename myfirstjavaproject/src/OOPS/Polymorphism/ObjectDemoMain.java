package OOPS.Polymorphism;

public class ObjectDemoMain {
    public static void main(String[] args) {
        ObjectDemo obj1 = new ObjectDemo(111,"Radhe");
        ObjectDemo obj2 = new ObjectDemo(111,"Radhe");
        System.out.println(obj1.hashCode());
        System.out.println(obj2.hashCode());

        ObjectDemo obj3=obj2;
        System.out.println(obj3.hashCode());
        //HASHCODE IS A RANDOM NUMBER ASSOCIATED WITH A OBJECT 
        // HASHCODE CAN BE USED TO CHECK WHETHER IF TWO OBJECTS ARE EQUAL OR NOT

        if(obj1.equals(obj2)){
            System.out.println("Both objects are equal");
        }

        if(obj1==(obj2)){
            System.out.println("Both objects are equal");
        }

        if(obj3==(obj2)){
            System.out.println("Both objects are equal==");
        }

        ObjectDemo obj5 = new ObjectDemo(11);
        ObjectDemo obj4 = new ObjectDemo(11);

        if(obj4.equals(obj5)){
            System.out.println("Both objects are equal      ....");
        }


        if(obj3 instanceof ObjectDemo){
            System.out.println("Object is the instance of class");
        }
        System.out.println(obj5.getClass());

        
    }
}
