package Arrays;

import java.util.*;

public class StairCaseSearch {
    public static void Search(int arr[][], int m, int n, int key) {
        int ptr = n - 1;
        int row = 0;
        boolean found = false;
        while (found == false) {
            if (key == arr[row][ptr]) {
                System.out.print("Found at " + row + "," + ptr);
                found = true;
            } else if (key < arr[row][ptr]) {
                ptr--;
            } else if (key > arr[row][ptr]) {
                row++;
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
