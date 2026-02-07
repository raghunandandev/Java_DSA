package Basicsofjava;
import java.util.*;
public class Calculator {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter 1st number :");
        int a=sc.nextInt();
        System.out.print("Enter 2nd number :");
        int b=sc.nextInt();
        char op=sc.next().charAt(0);
        switch(op){
            case '+':
                System.out.print(a+b);
                break;
            case '-':
                System.out.print(a-b);
                break;
            case '*':
                System.out.print(a*b);
                break;
            case '/':
                System.out.print(a/b);
                break;
            default:
                System.out.print("Invalid Entry ");                
        }
        sc.close();   
    }
}
