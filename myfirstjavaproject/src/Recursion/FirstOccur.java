package Recursion;

public class FirstOccur {
    public static int find(int arr[] , int key ,int i){
        if(i>arr.length-1){
            return i;
        }
        if(arr[i]==key){
            return i;
        }
        return find(arr, key, i+1);
    }
    public static void main(String args[]){
        int [] arr = {2,3,4,5,6,4,6,7,8,8,9};
        int idx = find(arr, 2, 0);
        if(idx>arr.length-1){
            System.out.println("Not Found ");
        }
        else{
            System.out.println("Found at index "+idx);
        }
    }
}
