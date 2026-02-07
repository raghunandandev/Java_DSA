package OOPS.Abstraction;

public class Main {
    public static void main(String[] args) {
            //Parent parObj = new Parent(21); We cannot instantiate the parent class as we have declared it as abstract
        // it means that we cannot create object of abstract class
        // since we have created abstract methods in Parent class that is methods without body
        // and if we allowed to create object of that abstract class then we have to write the body
        // of that abstract method which is absurd i.e. not allowed
        // we can only access that with of child class and abstract methods of Parent class
        // should be overriden in child class

        Son son = new Son(20);
        System.out.println(son.age);
        son.career();
        son.partner();

        Daughter dtr = new Daughter(32);
        System.out.println(dtr.age);
        dtr.career();
        dtr.partner();

        son.normal();// I can access this method as Son class in inheriting the Parent class
        dtr.normal();

        // now I am creating the ref of parent class and object of son class
        // here I have created ref of parent type but the object is of Son type
        // so what method will be accessed is decided by parent ref but which methods can be 
        // accessed is decided by object
        Parent parObj = new Son(32);
        parObj.normal();
        parObj.career();
        System.out.println(parObj.age);

        //calling static method
        Parent.staticMethod();

        son.finalMethod();
    }
    

}
