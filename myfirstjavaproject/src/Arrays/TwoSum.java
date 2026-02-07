package Arrays;

public class TwoSum {
    public static void Twosum(int arr[],int target){
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(target==arr[i]+arr[j]){
                    System.out.print(i+","+j);
                    return;
                }
            }
        }
    }
    public static void main(String args[]){
        int[] arr={1,2,3,4,5,6,7,8};
        int target=9;
        Twosum(arr,target);
    }
}
