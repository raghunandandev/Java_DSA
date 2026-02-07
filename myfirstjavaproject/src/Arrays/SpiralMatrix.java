package Arrays;
import java.util.*;
public class SpiralMatrix {
    //Scanner sc=new Scanner(System.in);
    public static void Spiral(int matrix[][],int n){
        //int mv=n%2==0?n/2:n/2+1;int x=0,y=0;
        for(int i=0;i<n;i++){
            if(i%2!=0){
                for(int j=n-1;j>=0;j--){
                    System.out.print(matrix[i][j]+" ");
                }
            }
            else{
                for(int j=0;j<n;j++){
                    System.out.print(matrix[i][j]+" ");
                }
            }
            System.out.println();
        }

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt ();   
        int matrix[][]=new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                matrix[i][j]=sc.nextInt();
            }
            System.out.println();
        }
        Spiral(matrix,n);
    }
}
