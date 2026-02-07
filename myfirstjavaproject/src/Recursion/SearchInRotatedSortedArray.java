package Recursion;

public class SearchInRotatedSortedArray {
    public static int search(int arr[],int target,int si,int ei){
        if(si>ei){
            return -1;
        }
        int mid=si+(ei-si)/2;
        if(arr[mid] == target){
            return mid;
        }

        //Now search for target in the left of the mid
        if(arr[si] <= arr[mid]){
            //check if the target is in left of mid value
            if(arr[si] <= target && target <= arr[mid]){
                return search(arr,target,si,mid-1);
            }else{
                return search(arr,target,mid+1,ei);
            }
        }else{//if(target <= arr[ei])
            //check if the target in the right of mid value
            if(arr[mid] <= target && target <= arr[ei]){
                return search(arr, target, mid+1, ei);
            }else{
                return search(arr, target, si, mid-1);
            }
        }
    }
    public static void main(String[] args) {
        int arr[] = {6,7,8,9,0,1,2,3,4,5};

        int target = 3;
        int targetIndex= search(arr,target,0,arr.length-1);
        System.out.println(targetIndex);
    }
}
