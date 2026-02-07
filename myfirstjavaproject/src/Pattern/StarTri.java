package Pattern;
import java.util.*;
public class StarTri {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int i,j;
        for(i=1;i<=5;i++){
            for(j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println("Printing Reverse star triangle");
        for(i=1;i<=4;i++){
            for(j=i;j<=4;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println();
        System.out.println("Printing Right aligned * triangle");
        for(i=0;i<=4;i++){
            for(j=4;j>=0;j--){
                if(j>i){
                    System.out.print(" ");
                }
                else{
                    System.out.print("*");
                }
            }
            System.out.println();
        }
        System.out.println("printing Equilateral * triangle and arrow combined with it");
        int n;
        System.out.print("Enter size of arrow :");
        n=sc.nextInt();
        System.out.println();
        for(i=0;i<=(n-1);i++){
            for(j=(n-1);j>=i;j--){
                if(j>i) System.out.print(" ");
                else{
                    for(int k=0;k<=2*j;k=k+1){
                        System.out.print("*");
                    }
                }
            }
            System.out.println();
        }
        //This is for arrow tail
        for(i=0;i<=n-1;i++){
            for(j=0;j<=n;j++){
                if(j==(n-2) || j==(n-1) ||j==n){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        System.out.println();
        // *****
        //  ****
        //   ***
        //    **
        //     *
        for(i=0;i<=4;i++){
            for(j=0;j<=4;j++){
                if(j<i){
                    System.out.print(" ");
                }
                else{
                    System.out.print("*");
                }

            }
            System.out.println();
        }
    }
}
