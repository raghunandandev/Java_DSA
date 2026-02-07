package OOPS;

public class Singleton {
    public static void main(String[] args) {
        Defence defObj1 = Defence.getInstance(5);
        System.out.println(defObj1.a);

        Defence defObj2 = Defence.getInstance(10);
        System.out.println(defObj2.a);// output is 5 this is object is created only once 
        //which means that defObj1 And defObj2 are just the reference variable pointing at the
        //same memory address i.e. object 
    }
}

class Defence{
   private static Defence instance;

   int a;
    private Defence(int a){
        this.a=a;
    }

    //creating a method to create an instance
    public static Defence getInstance(int a){
        if(instance == null){
            instance = new Defence(a);
            return instance;
        }else{
            return instance;
        }
    }
}
