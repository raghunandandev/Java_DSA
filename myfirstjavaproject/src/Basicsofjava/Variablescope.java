package Basicsofjava;
public class Variablescope {
    public static void main(String args[]){
        {int x=10;
        {
            x=20;
            //if we write like int x=20 it'll result in error duplicate local variable
            System.out.println(x);
        }
        }
        int b=10,c=12,d=15;
        int a;
        a=b+++d+++c;
        System.out.println(b);
        System.out.println(a+" "+d);
    }
}
