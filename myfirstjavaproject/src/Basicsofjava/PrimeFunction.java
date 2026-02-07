package Basicsofjava;
import java.util.*;

public class PrimeFunction {
    public static void CheckPrime(int n){
        int i;
        for(i=2;i<n;i++){
            if(n%i==0){
                System.out.print("Not Prime");
                break;
            }
        }
        if(i==n){
            System.out.print("Prime ");
        }
        else if(n==1){
            System.out.print("Not Prime");
        }
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        CheckPrime(num);

        sc.close();
    }
}
