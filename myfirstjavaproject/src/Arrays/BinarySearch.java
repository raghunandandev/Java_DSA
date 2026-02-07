package Arrays;

public class BinarySearch {
    public static int BinSearch(int arr[],int key){
        int st=0,end=(arr.length)-1;
        while(st<=end){
            int mid=(st+end)/2;
            if(arr[mid]==key){
                return mid;
            }
            else if(arr[mid]>key){
                end=mid-1;
            }
            else if(arr[mid]<key){
                st=mid+1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int arr[]={2,3,4,5,4,3,6};
        int key=5;
        System.out.print(BinSearch(arr,key));        
    }
}
