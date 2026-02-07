package OOPS;
public class ConstructorOverloading {
    public static void main(String args[]){
        Sum obj1 = new Sum();
        System.out.println(obj1.sum);

        Sum obj2 = new Sum(23,3);
        System.out.println(obj2.sum);

        System.out.println(new Sum(1,2,3).sum);
    }
}
class Sum{
    int sum;
    Sum(){
        this.sum=0;
    }
    Sum(int a,int b){
        this.sum=a+b;
    }
    Sum(int a,int b,int c){
        this.sum=a+b+c;
    }
}
