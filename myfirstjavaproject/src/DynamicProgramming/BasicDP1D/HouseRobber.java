package DynamicProgramming.BasicDP1D;

import java.util.Arrays;

public class HouseRobber {
    public static int houseRobber(int i,int []nums,int dp[]){
        if(i < 0){
            return 0;
        }
        if(dp[i] != -1){
            return dp[i];
        }

        int rob = nums[i] + houseRobber(i-2,nums,dp);
        int notRob = houseRobber(i-1,nums,dp);

        return dp[i]= Math.max(rob,notRob);
    }
    public static int rob(int[] nums) {
        int n = nums.length;
        
        int dp[] = new int[n+1];
        
        Arrays.fill(dp,-1);
        
        return houseRobber(n-1,nums,dp);
    }
    public static void main(String[] args) {
        int nums[] = {3,2,4,5,3};
        System.out.println(rob(nums));
    }
}
