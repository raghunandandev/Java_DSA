package Arrays;
import java.util.*;
public class DiagonalSum {
    public static int SumDiagonal(int arr[][],int n){
        int diagSum=0;
        for(int i=0;i<n;i++){
            int j=n-1-i;
            diagSum+=arr[i][i];
            if(i!=j){
                diagSum+=arr[i][j];
            }
        }
        return diagSum;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int matrix[][]=new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                matrix[i][j]=sc.nextInt();
            }
        }
        System.out.println("Sum of diagonal element is :"+SumDiagonal(matrix, n));
    }
}
