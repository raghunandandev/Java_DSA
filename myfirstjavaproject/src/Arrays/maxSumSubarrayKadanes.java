package Arrays;
import java.util.*;
public class maxSumSubarrayKadanes {
    public static void KadanesSubArray(int[] arr){
        int crr_sum=0;
        int max_sum=Integer.MIN_VALUE;
        
        for(int i=0;i<arr.length;i++){
            crr_sum=crr_sum+arr[i];
            if(crr_sum<0){
                crr_sum=0;
            }
            if(max_sum<crr_sum){
                max_sum=crr_sum;
            }
        }
        
        // int[] arr={-2,-3,-4,-1,-9};
        if(max_sum==0){
            max_sum=Integer.MIN_VALUE;
            for(int i=0;i<arr.length;i++){
                if(max_sum<(arr[i])){
                    max_sum=arr[i];
                
                }
            }   
        }
        System.out.print(max_sum);
    }
    public static void main(String[] args) {
        //int arr[]={-2,-3,4,-1,-2,1,5,-3};
         int[] arr={-2,-3,-4,-1,-9};
        KadanesSubArray(arr);
    }
}
