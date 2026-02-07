package DynamicProgramming;

import java.util.Arrays;

public class UnboundedKnapsack {

    static int unboundedKnapsack(int[]val,int[] wt,int W,int n,int[][] dp){
        if(W == 0 || n == 0){
            return 0;
        }
        if(dp[n][W] != -1){
            return dp[n][W];
        }
        
        if(wt[n-1] <= W){
            int incProfit = val[n-1] + unboundedKnapsack(val,wt,W-wt[n-1],n,dp);
            int excProfit = unboundedKnapsack(val,wt,W,n-1,dp);
            return dp[n][W] = Math.max(incProfit,excProfit);
        }else{
            return dp[n][W] = unboundedKnapsack(val,wt,W,n-1,dp);
        }
    }
    static int knapSack(int val[], int wt[], int capacity) {
        int n = val.length;
        int dp[][] = new int[n+1][capacity+1];
        
        for(int[] arr:dp){
            Arrays.fill(arr,-1);
        }
        
        return unboundedKnapsack(val,wt,capacity,n,dp);
    }

    public static int unboundedKnapsackTab(int[] nums,int[] wt,int W){
        int n = nums.length;
        int dp[][] = new int[n+1][W+1];

        for(int i=1;i<=n;i++){
            for(int j=1;j<=W;j++){
                int val = nums[i-1];
                int w = wt[i-1];

                if(w <= j){//valid           include         exclude
                    dp[i][j] = Math.max(val + dp[i][j-w] ,dp[i-1][j]);
                }else{//invalid    exclude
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

        return dp[n][W];
    }
    public static int knapsackSpaceOpt(int nums[],int wt[],int W){
        int n = nums.length;
        int dp[] = new int[W+1];
        
        for(int w=0;w<=W;w++){
            dp[w] = (w / wt[0]) * nums[0];
        }

        for(int i=1;i<n;i++){
            for(int w=0;w<=W;w++){
                int exclude = dp[w];
                int include = -1;

                if(wt[i] <= w){
                    include = nums[i] + dp[w - wt[i]];
                }

                dp[w] = Math.max(exclude,include);

            }
        }
        return dp[W];
    }
    public static void main(String[] args) {
        int[] nums = {15,14,10,45,30};
        int[] wt = {2,5,1,3,4};

        int W = 7;
        int maxProfit = knapsackSpaceOpt(nums,wt,W);

        //int profit = unboundedKnapsackTab(nums,wt,W);
        int profitMemo = knapSack(nums, wt, W);
        System.out.println(profitMemo);
    }
}
