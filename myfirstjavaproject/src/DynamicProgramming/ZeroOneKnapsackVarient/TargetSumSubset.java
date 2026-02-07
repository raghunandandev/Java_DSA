package DynamicProgramming.ZeroOneKnapsackVarient;

import java.util.Arrays;

public class TargetSumSubset { 
    public static int targetSum(int nums[],int n,int target,int dp[][]){
        if(target == 0){
            return 1;
        }else if(n == 0){
            return 0;
        }
        if(dp[n][target] != -1){
            return dp[n][target];
        }
        if(nums[n-1] <= target){
            int include = targetSum(nums, n-1, target-nums[n-1],dp);
            int exclude = targetSum(nums, n-1, target,dp);
            return dp[n][target] = include + exclude;
        }else{ 
            return dp[n][target] = targetSum(nums, n-1, target,dp);
        }
    }
    public static int targetSumSubsetTab(int nums[],int target){
        int n = nums.length;
        int[][] dp = new int[n+1][target+1];

        for(int i=0;i<=target;i++){
            dp[0][i] = 0; 
        }
        for(int i=0;i<=n;i++){
            dp[i][0] = 1;
        }

        for(int i=1;i<=n;i++){
            for(int j=1;j<=target;j++){
                int val = nums[i-1];
                if(val <= j){//valid case
                    int include = dp[i-1][j-val];
                    int exclude = dp[i-1][j];
                    dp[i][j] = include+exclude;
                }else{//invalid case
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        for(int[] arr:dp){
            for(int ele:arr){
                System.out.print(ele + "  ");
            }
            System.out.println();
        }
        return dp[n][target];
    }
    public static boolean targetSumOptimizedDp(int nums[],int target){
        int n = nums.length;
        boolean dp[] = new boolean[target+1];
        dp[0] = true;

        for(int i=0;i<n;i++){
            for(int sum = target;sum >= nums[i];sum--){
                dp[sum] = dp[sum - nums[i]] || dp[sum];
            }
        }
        return dp[target];
    }
    public static void main(String[] args) {
        int target = 10;
        int[] nums = {2,4,7,1,3};
        int n = nums.length;
        System.out.println(targetSumOptimizedDp(nums,target));

        // int dp[][] = new int[n+1][target+1];
        // for(int arr[]:dp){
        //     Arrays.fill(arr,-1);
        // }
        // int count = targetSum(nums,n,target,dp);
        // System.out.println(count);

        int countTab = targetSumSubsetTab(nums, target);
        System.out.println(countTab);
    }
}
