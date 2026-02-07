package Arrays;
import java.util.*;
public class SubArray {
    public static void subarray(int[] arr){
        int n=arr.length;
        int max_sum=Integer.MIN_VALUE;
        int min_sum=Integer.MAX_VALUE;
        
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                int sum=0;
                for(int k=i;k<=j;k++){
                    System.out.print(arr[k]+" ");
                    sum=sum+arr[k];
                }
                if(max_sum<sum){
                    max_sum=sum;
                }
                if(min_sum>sum){
                    min_sum=sum;
                }
                System.out.println();
            }
            System.out.println();
            System.out.println();
        }
        System.out.println("Max Sum"+max_sum+"\n Min Sum "+min_sum);
    }
    public static void main(String[] args) {
        int arr[]={2,4,6,8,10};
        subarray(arr);
    }
}
