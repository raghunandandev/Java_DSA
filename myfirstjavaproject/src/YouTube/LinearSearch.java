package YouTube;

public class LinearSearch {
    public static boolean linearSearch(int arr[],int n,int target){

        for(int i=0; i<=n-1; i++){
            int currEle = arr[i];
            if(currEle == target){
                return true;
            }
        }

        return false;
    }
    public static void main(String[] args) {
        int arr[] = {-1,9,5,4,6,7,5};
        int n = arr.length;

        int target = 99;

        boolean result = linearSearch(arr,n,target);
        System.out.println("Target element is present : "+result);

    }
}
