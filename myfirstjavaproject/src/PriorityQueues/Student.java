package PriorityQueues;

public class Student implements Comparable<Student> {
    String name;
    int id;
    public Student(String name, int id) {
        this.name = name;
        this.id = id;
    }
    
    @Override
    public int compareTo(Student that){
        return this.id - that.id;
    }
}
