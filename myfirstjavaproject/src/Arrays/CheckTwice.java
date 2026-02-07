package Arrays;

public class CheckTwice {
    public static boolean Check(int arr[]){
        int n=arr.length;
        int i=0,j=n-1;
        while(i<=j){
            if(arr[i]==arr[j]){
                return true;
            }
            i++;j--;
        }
        return false;    
    }
    public static void main(String[] args) {
        int[] arr={1,2,3,5,5,4,5,6,8,7,8};
        //int[] arr={1,2,3,5};
        System.out.println(Check(arr));
    }
}
