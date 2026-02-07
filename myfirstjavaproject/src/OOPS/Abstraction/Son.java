package OOPS.Abstraction;

public class Son extends Parent{

    public Son(int age){
        super(age);
    }

    @Override
    void career() {
       System.out.println("I will be a software engineer at google");
        
    }

    @Override
    void partner() {
        System.out.println("Caring ");
        
    }
    
    // @Override
    // void finalMethod(){
    //     System.out.println("trying to override the final method");
    // }
    // cannot override the final method in parent class
}
