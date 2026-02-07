package DynamicProgramming.ZeroOneKnapsackVarient;

import java.util.Arrays;

public class ZeroOneKnapsack {
    public static int knapsack(int val[],int wt[],int w,int n, int[][] dp){
        if(w == 0 || n == 0){
            return dp[n][w] = 0;
        }
        if(dp[n][w] != -1){
            return dp[n][w];
        }

        if(wt[n-1] <= w){
            int includeValue = val[n-1] + knapsack(val, wt, w-wt[n-1], n-1, dp);
            int excludeValue = knapsack(val, wt, w, n-1, dp);
            dp[n][w] = Math.max(includeValue,excludeValue);
            return dp[n][w];
        }else{
            return dp[n][w] = knapsack(val, wt, w, n-1, dp);
        }
    }
    public static int knapsackTab(int val[],int wt[],int W){
        int n = val.length;
        int dp[][] = new int[n+1][W+1];

        for(int i = 0;i<dp.length;i++){
            dp[i][0] = 0;
        }
        for(int j = 0;j<W;j++){
            dp[0][j] = 0;
        }

        for(int i=1;i<=n;i++){//items
            for(int j = 1;j<=W;j++){//capacity
                int v = val[i-1];
                int w = wt[i-1];

                //for valid case w<=j
                if(w <= j){
                    int incProfit = v + dp[i-1][j-w];
                    int excProfit = dp[i-1][j];
                    dp[i][j] = Math.max(incProfit,excProfit);
                }else{//invalid case
                    dp[i][j] = dp[i-1][j];

                }
            }
        }
        for(int[] arr:dp){
            for(int ele : arr){
                System.out.print(ele+"  ");
            }
            System.out.println();
        }
        return dp[n][W];
    }
    public static int knapsackSpaceOptimized(int W, int val[], int wt[]) {
        
        int n = val.length;
        int dp[] = new int[W+1];
        
        for(int i=0;i<n;i++){
            for(int w=W;w>=wt[i];w--){
                dp[w] = Math.max(dp[w],val[i]+dp[w-wt[i]]);
            }
        }
        return dp[W];
    }
    public static void main(String[] args) {
        int[] val = {15,14,10,45,30};
        int[] wt = {2,5,1,3,4};

        int n = val.length;
        int w = 7;
        int profit = knapsackSpaceOptimized(w, val, wt);
        System.out.println(profit);
        

        // int dp[][] = new int[n+1][w+1];
        // for(int[] arr:dp){
        //     Arrays.fill(arr,-1);
        // }
        // int maxProfit = knapsack(val, wt, w, n, dp);

        // for(int[] arr:dp){
        //     for(int ele : arr){
        //         System.out.print(ele+"  ");
        //     }
        //     System.out.println();
        // }

        int maxProfit = knapsackTab(val, wt, w);

        System.out.println("maxProfit :"+maxProfit);
    }
}
