package Basicsofjava;
import java.util.*;
public class LargestNum {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int num1,num2,num3;
        System.out.print("Enter first Number :");
        num1=sc.nextInt();
        System.out.print("Enter Second Number :");
        num2=sc.nextInt();
        System.out.print("Enter Third Number :");
        num3=sc.nextInt();
        int max;
        if(num1>num2 && num1>num3){
            max=num1;
        }
        else if(num2>num1 && num2>num3){
            max=num2;
        }
        else{
            max=num3;
        }
        System.out.println("Largest of three numbers is "+max);
        sc.close();
    }
}
