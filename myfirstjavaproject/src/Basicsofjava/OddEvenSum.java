package Basicsofjava;
import java.util.*;
public class OddEvenSum {
    public static void main(String args[]){
        Scanner sc=new Scanner (System.in);
        int num,sumodd=0,sumeven=0;char ans;
        do{
            num=sc.nextInt();
            if(num%2==0){
                sumeven+=num;
            }
            else{
                sumodd+=num;
            }
            System.out.print("Want to enter again(y or n)");
            ans=sc.next().charAt(0);
        }while(ans=='y');
        System.out.println("Sum of Even Entries :"+sumeven);
        System.out.println("Sum of Odd Entries :"+sumodd);
        sc.close();
    }

}
