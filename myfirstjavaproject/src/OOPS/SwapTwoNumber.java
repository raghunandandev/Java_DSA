package OOPS;
import java.util.*;
public class SwapTwoNumber {
    int a;
    int b;

    public void swap(SwapTwoNumber swap){
        int temp = swap.a;
        swap.a=swap.b;
        swap.b=temp;

    }
    public static void main(String args[]){
        SwapTwoNumber obj = new SwapTwoNumber();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first Number:");
        obj.a=sc.nextInt();

        System.out.println("Enter the second number:");
        obj.b=sc.nextInt();

        obj.swap(obj);

        System.out.println("a="+obj.a+" "+"b="+obj.b);
    }
}
