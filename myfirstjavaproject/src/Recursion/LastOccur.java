package Recursion;

public class LastOccur {
    public static int find(int arr[] ,int key , int i){
        if(i== (-1)){
            return -1;
        }

        if(arr[i]==key){
            return i ;
        }
        return find(arr,key,i-1);
    }
    public static void main(String args[]){
        int arr[] = {12,34,56,8,9,6,3,3,7,9};
        System.out.println(find(arr,120,arr.length-1));
    }
}
