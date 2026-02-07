package OOPS2;

public class BasicsOfOOP {
    public static void main(String args[]){
        Human hum1 = new Human();
        hum1.name="Rahul";
        hum1.age=20;
        hum1.salary=35000;
        System.out.println(hum1.name+" "+hum1.age+" "+hum1.salary);

        Human hum2 = new Human();
        hum2.name="Neha";
        hum2.age=23;
        hum2.salary=30000;
        System.out.println(hum2.name+" "+hum2.age+" "+hum2.salary);

        Human hum3 ; // here we have created a reference variable hum3 is just a reference vlariable created in stack , it is not pointing to any memory address 
        
        hum3 = new Human();// hum3 reference variable is pointing to some memory location
        hum3.name="Nishant";
        hum3.age=26;
        hum3.salary=40000;
        System.out.println(hum3.name+" "+hum3.age+" "+hum3.salary);

        Human hum4 = new Human();//calling the default constructor
        System.out.println(hum4.name+" "+hum4.age+" "+hum4.salary);

        Human hum5 = new Human("Preeti",21,10000);
        System.out.println(hum5.name+" "+hum5.age+" "+hum5.salary);
        Human hum6 = new Human("Raghav",45,60000);
        System.out.println(hum6.name+" "+hum6.age+" "+hum6.salary);

        Human hum7 = new Human(hum5); // hum5 is an object
        System.out.println(hum5.name+" "+hum5.age+" "+hum5.salary);
        System.out.println(hum7.name+" "+hum7.age+" "+hum7.salary);   

        Human hum8 = new Human();
        System.out.println(hum8.name+" "+hum8.age+" "+hum8.salary);

        Human hum9 = hum8;
        hum9.name="Mohan";
        System.out.println(hum8.name+" "+hum8.age+" "+hum8.salary);
        System.out.println(hum9.name+" "+hum9.age+" "+hum9.salary);
        
    }
}

// class Human {
//     String name;
//     int age;
//     int salary;

//     public Human(String name, int age, int salary, int height) {
//         this.name = name;
//         this.age = age;
//         this.salary = salary;
//         this.height = height;
//     }

//     public Human(){ // this is a default constructor
//         this("Radhe",23,50000);//calling a constructor from another constructor
//         // name = "Rohit";
//         // age = 34;
//         // salary = 54000; 
        
//     }

//     public Human(String name,int age , int salary){
//         this.name=name;// hum6.name = name; internal working will be like this
//         this.age=age; // hum6.age = age;
//         this.salary=salary;
//     }

//     int height;
//     public Human(Human obj){
//         this.name = obj.name;
//         this.age = obj.age;
//         this.salary = obj.salary;
//     }

    // @Override
    // protected void finalize() throws Throwable{
    //     System.out.println("I have destroyed your object !!!!! hahahaha.......");
    // }

    
// }