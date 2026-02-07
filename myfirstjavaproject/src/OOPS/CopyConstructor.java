package OOPS;

public class CopyConstructor {
    public static void main(String args[]){
        System.out.println("Calling object 1");
        CopyCons obj1=new CopyCons(10,"Gagan");
        obj1.print();

        System.out.println("\nCalling object 2");
        CopyCons obj2 = new CopyCons(obj1);
        obj2.print();
    }
}

class CopyCons{
    int roll;
    String name;

    void print(){
        System.out.println(this.roll+" "+this.name);
    }

    CopyCons(int r,String name){
        this.roll=r;
        this.name=name;
    }

    CopyCons(CopyCons obj1){
        this.roll=obj1.roll;
        this.name=obj1.name;
    }
}
