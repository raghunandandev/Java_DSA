package OOPS.Polymorphism;

public class ObjectDemo {
    int num;
    String name;

    
    public ObjectDemo(){
        this.num=111;
        this.name="Radhe";
    }
    public ObjectDemo(int num,String name){
        this.num=num;
        this.name=name;

    }


    // DO IT LATER
    // @Override
    // protected Object clone() throws CloneNotSupportedException {
    //     // TODO Auto-generated method stub
    //     return super.clone();
    // }

    public ObjectDemo(int num) {
        this.num = num;
    }

    @Override
    public boolean equals(Object obj) {
        // TODO Auto-generated method stub
        //return super.equals(obj);

        return this.num == ((ObjectDemo)obj).num;
    }
    //COVERED IN GARBAGE COLLECTOR CHECK THAT FOR YOUR REFERENCE
    // @Override
    // protected void finalize() throws Throwable {
    //     // TODO Auto-generated method stub
    //     super.finalize();
    // }

    @Override
    public int hashCode() {
        // TODO Auto-generated method stub
        return super.hashCode();
        //return num; overrided the hashcode method of object class
    }

    @Override
    public String toString() {
        // TODO Auto-generated method stub
        return super.toString();
    }
    
}
