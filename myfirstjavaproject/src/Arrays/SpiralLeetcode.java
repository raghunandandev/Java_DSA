package Arrays;
import java.util.*;
public class SpiralLeetcode {
    public static void Spiral(int matrix[][],int m,int n){
        int rs=0,re=m-1;
        int cs=0,ce=n-1;
        while(rs<=re && cs<=ce){
            //top
            for(int i=cs;i<=ce;i++){
                System.out.print(matrix[rs][i]+" ");
            }
            //right
            for(int i=rs+1;i<=re;i++){
                System.out.print(matrix[i][ce]+" ");
            }
            //bottom
            for(int i=ce-1;i>=cs;i--){
                if(rs==re){
                    break;
                }
                System.out.print(matrix[re][i]+" ");
            }
            //left
            for(int i=re-1;i>=rs+1;i--){
                if(cs==ce){
                    break;
                }
                System.out.print(matrix[i][cs]+" ");
            }
            rs++;re--;
            cs++;ce--;
        }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int m=sc.nextInt();
        int n=sc.nextInt();
        int matrix[][] = new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                matrix[i][j]=sc.nextInt();
            }
            System.out.println();
        }
        Spiral(matrix,m,n);
    }
}
