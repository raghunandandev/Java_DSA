package Arrays;

public class ProductArrLeet238 {
    public static void main(String[] args) {
        int nums[] = new int[]{-1,1,0,3,-3};
        nums = productExceptSelf(nums);
        for(int ele : nums){
            System.out.print(ele+" ");
        }
    }
    public static int[] productExceptSelf(int[] nums) {
        int ans[] = new int[nums.length];int prod=1;
        int cntZero = 0;
        for(int i = 0 ; i < nums.length ;i++){
            prod=prod*nums[i];
            if(nums[i] == 0){
                cntZero++;
            }
        }
        if(cntZero == 0){
            for(int i=0; i<nums.length ;i++){
                ans[i] = prod/nums[i];
            }
            return ans;
        }else if(cntZero >= 2){
            return ans;
        }else if(cntZero == 1){
            int idxZero=0;
            int prodZero=1;
            for(int i=0;i< nums.length;i++){
                if(nums[i] == 0){
                    idxZero = i;
                }
                if(nums[i] != 0){
                    prodZero *= nums[i];
                }
            }
            ans[idxZero] = prodZero;

            return ans;
        }
        
       
        return ans;
    }
}
