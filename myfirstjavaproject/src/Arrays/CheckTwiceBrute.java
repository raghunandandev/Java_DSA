package Arrays;
import java.util.*;
public class CheckTwiceBrute {
    public static boolean Check(int[] arr){
        int count = 0;
        for(int i=0;i<arr.length;i++){
            for( int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    count++;
                    if(count==2){
                        return true;
                    }
                }
            }
        }
        return false;
    }
    public static void main(String[] args) {
        // int[] arr={1,2,3,5,5,4,5,6,8,7,8};
        int[] arr={1,2,3,5};
        System.out.println(Check(arr));
    }
}
