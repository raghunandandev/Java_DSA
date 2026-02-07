package Arrays;

public class MonotonicIncOrDec {
    public static boolean isMonotonic(int[] nums) {
        int i = 0 ;
        int j = nums.length-1;
        
        boolean mi = true;
        boolean md = false;
        while(i<j){ //1,3,2,4
            if(nums[i]>nums[j]){
                if(i>0 && mi == true){
                    return false;
                }
                mi = false;
                md = true;
               
            }
           
            i++;
        }

        if(mi == true && md == false){
            return true;
        }
        else if(mi == false && md == true){
            return true;
        }
        else{
            return false;
        }
    }
}
