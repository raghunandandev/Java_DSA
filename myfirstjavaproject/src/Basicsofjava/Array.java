package Basicsofjava;
import java.util.*;
public class Array {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int arr[]={3,2,5,3,2};
        int[] arr2;
        arr2=new int[10];
        for(int i=0;i<arr2.length;i++){
            System.out.printf("Enter element at index %d :",i);
            arr2[i]=sc.nextInt();
        }
        for(int k=0;k<arr2.length;k++){
            System.out.print(arr2[k]+" ");
        }
        System.out.println();
        for(int j=1;j<arr.length;j++){
            for(int k=0;k<j;k++){
                if(arr[j]<arr[k]){
                    int t=arr[j];
                    arr[j]=arr[k];
                    arr[k]=t;
                }
            }
        }
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        sc.close();
    }
}
