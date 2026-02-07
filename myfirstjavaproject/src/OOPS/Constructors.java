package OOPS;

public class Constructors {
    public static void main(String args[]){
        Student s1 = new Student();
        System.out.println("printing after constructor being called");

        Student s2 = new Student("Radhe");
        System.out.println(s2.name);
        System.out.println("Printing after constructor 2 ");

        Student s3 = new Student("Gautam" , 111);
        System.out.println(s3.name +" , " + s3.roll);
        System.out.println("Printing after constructor 3 ");

        System.out.println(s3.name);
    }
}

class Student{
    String name ;
    int roll ;
    int[] marks = new int[3];

    // This is also called constructor overloading 

    Student(){
        System.out.println("Constructor is being called .......");
    }
    Student(String name){
        this.name = name ;
    }

    Student(String name , int roll ){
        this.name = name ;
        this.roll = roll ;

    }
}
