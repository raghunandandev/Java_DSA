package OOPS.Abstraction;

public abstract class Parent { // we cannot make an abstract class as final as then
    // we cannot inherit it and hence cannot override its abstract method
    // a class can be either abstract or final at a time

    int age;

    public Parent(int age) {
        this.age = age;
    }

    // creating a static method in abstract class
    // we are able to create static method as static method are object independent
    // we can access it by class name
    static void staticMethod(){
        System.out.println("I am a static method in abstract class");
    }

    //abstract static void absStaticMethod(); we cannot do it
    //because we cannot override static methods

    final void finalMethod(){
        System.out.println("I am a pure final method in parent class");
    }

    //abstract final void absFinMethod();
    // we cannot declare a final method as abstract as final methods cannot be overriden
    
    
    //now create abstract methods that are to be overriden in child class

    abstract void career();
    abstract void partner();
    
    void normal(){
        System.out.println("This is a normal method in abstract class");
    }

}

