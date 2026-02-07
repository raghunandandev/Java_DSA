package OOPS;

public class StudentData {
    public static void main(String[] args) {
        

        // int roll[] = new int[40];

        // String name[] = new String[40];

        // float marks[] = new float[40];

        // student1
        // roll,name,marks of student1

        // System.out.println(roll[0]+","+name[0]+","+marks[0]);

        // Student obj = new Student();
        // int id;

        Student obj2 ;

        for(int i=0 ; i<1000000000;i++){
            obj2=new Student("Random name");
        }

        
        
    }
}

class Student{
    int roll;
    String name;
    float marks;

    

    // public Student() {
    //     this.roll = 32;
    //     this.name = "Radhe";
    //     this.marks = 32.43f;
    // }

    public Student(String name) {
        this.name = name;
    }

    @Override
    protected void finalize() throws Throwable{
        System.out.println("i have destroyed your object !!!!!!!! hahahahah..........");
    }

}
