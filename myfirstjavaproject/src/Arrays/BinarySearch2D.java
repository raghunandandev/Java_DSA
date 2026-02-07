package Arrays;
import java.util.*;
public class BinarySearch2D {
    public static void Search(int arr[][],int m,int n,int key){
        // int st=0;int end=n-1;
        for(int i=0;i<m;i++){
            int st=0;int end=n-1;
            while(st<=end){
                int mid=(st+end)/2;
                if(key==arr[i][mid]){
                    System.out.print("Found at "+i+","+mid);
                    return;

                }
                else if(key<arr[i][mid]){
                    end=mid-1;
                }
                else if(key>arr[i][mid]){
                    st=mid+1;
                }
            }
        }
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Rows :");
        int m = sc.nextInt();
        System.out.print("Enter Columns :");
        int n = sc.nextInt();
        int arr[][] = new int[m][n];
        System.out.println("Enter Matrix :");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter Key :");
        int key = sc.nextInt();
        Search(arr, m, n, key);

    }

}
