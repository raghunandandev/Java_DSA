package OOPS2;

public class Human {
    String name;
    int age;
    int salary;
    int height;
    public static int population;


    public Human(String name, int age, int salary, int height) {
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.height = height;
        population+=1;
    }

    public Human(){ // this is a default constructor
        this("Radhe",23,50000);//calling a constructor from another constructor
        // name = "Rohit";
        // age = 34;
        // salary = 54000; 
        
    }

    public Human(String name,int age , int salary){
        this.name=name;// hum6.name = name; internal working will be like this
        this.age=age; // hum6.age = age;
        this.salary=salary;
    }

   
    public Human(Human obj){
        this.name = obj.name;
        this.age = obj.age;
        this.salary = obj.salary;
    }

    @Override
    protected void finalize() throws Throwable{
        System.out.println("I have destroyed your object !!!!! hahahaha.......");
    }

    
}
