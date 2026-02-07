package Basicsofjava;
import java.util.*;
public class DoWhile {
    public static void main(String args[]){
        //Check Prime
        Scanner sc=new Scanner(System.in);
        int num,i;
        char ans;
        do{
            System.out.print("Enter Number to Check :");
            num=sc.nextInt();
            for(i=2;i<num;i++){
                if(num%i==0){
                    System.out.println("Not a prime number");
                    break;
                }
            }
            if(i==num){
                System.out.println("Prime Number");
            }
            System.out.print("Want to check again(y or n) :");
            ans=sc.next().charAt(0);
        }while(ans=='y');    
    }
}
