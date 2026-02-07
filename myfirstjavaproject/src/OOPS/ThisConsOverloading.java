package OOPS;
public class ThisConsOverloading {
    public static void main(String args[]){
        Box obj = new Box(5);
        System.out.println(obj.height);
    }
}                                                             

class Box{
    int boxNo;
    int height;
    int width;
    int length;
    Box(){
        this.boxNo=0;
        this.height=0;
        this.width=0;
        this.length=0;  
    }
    Box(int boxNo){
        this();  //this reference is used to call default constructor
        this.boxNo=boxNo;
    }
}