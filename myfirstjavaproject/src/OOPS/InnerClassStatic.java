package OOPS;

public class InnerClassStatic {
    //the outer class cannot be made static because if we do that then we cannot create object of it
    //and hence inner methods variables classes cannot be accessed

    static class InnerClass{
        String name;

        public InnerClass(String name){
            this.name = name;
        }
    }

    class InnerClass2{
        int id;

        InnerClass2(int id){
            this.id=id;
        }

        void print(){
            System.out.println(this.id);
        }
    }

    public static void main(String[] args) {

        InnerClass obj1 = new InnerClass("Madhav");
        InnerClass obj2 = new InnerClass("Radhe");
        
        System.out.println(obj1.name);
        System.out.println(obj2.name);

        new InnerClassStatic().new InnerClass2(34).print();

        InnerClassStatic outObj = new InnerClassStatic();
        InnerClass2 in2Obj = outObj.new InnerClass2(43);
        in2Obj.print();
        

    }
}
