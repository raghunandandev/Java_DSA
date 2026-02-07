package Pattern;
import java.util.*;
public class Quadrilateral {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int i,j,k;
        System.out.println("Printing Rectangle");
        for(i=0;i<3;i++){
            for(j=0;j<7;j++){
                if(i==0 || i==2 || j==0 ||j==6){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }

            }
            System.out.println();
        }
        System.out.println("Solid Rhombus");
        for(i=0;i<5;i++){
            for(j=4;j>=i;j--){
                if(j>i){
                    System.out.print("   ");
                }
                else{
                    for(k=0;k<5;k++) //To make it parallelogram k >i,j
                        System.out.print("*  ");
                }

            }
            System.out.println();
        }
         System.out.println("Swastik");
         for(i=0;i<7;i++){
            for(j=0;j<7;j++){
                if(i==3||j==3||(i==0 && j>=3)||(i==6 && j<=3)||(j==0 && i<=3)||(j==6 && i>=3)){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
         }
        //Rhombus
        int n=sc.nextInt();
        //     *****
        //    *****
        //   *****
        //  *****
        // *****
        int sp=n-1;int st=n,nol=1;
    while(nol<=n){
        for(i=0;i<sp;i++){
            System.out.print("  ");
        }
        for(j=0;j<st;j++){
            System.out.print("* ");
        }
        System.out.println();
        sp--;nol++;
    } 
    } 
}
