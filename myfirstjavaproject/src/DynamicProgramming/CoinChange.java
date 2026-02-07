package DynamicProgramming;

import java.util.Arrays;

public class CoinChange {
    public static int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int[][] dp = new int[n+1][amount+1];

        for(int j=0;j<=amount;j++){
            dp[0][j] = Integer.MAX_VALUE;
        }
        for(int i=0;i<=n;i++){
            dp[i][0] = 0;
        }

        for(int i=1;i<=n;i++){
            for(int j=1;j<=amount;j++){
                int coin = coins[i-1];

                if(coin <= j){
                    //valid case
                    int include = dp[i][j-coin] != Integer.MAX_VALUE? 1 + dp[i][j-coin] : Integer.MAX_VALUE;
                    int exclude = dp[i-1][j];
                    dp[i][j] = Math.min(include,exclude);
                }else{//invalid case
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        return dp[n][amount] == Integer.MAX_VALUE ? -1 : dp[n][amount];
    }
    public static int coinChangeMemo(int amount,int coins[],Integer dp[]){
        if(amount < 0) return Integer.MAX_VALUE;
        if(amount == 0) return 0;

        if(dp[amount] != null) return dp[amount];

        int min = Integer.MAX_VALUE;
        for(int coin : coins){
            int res = coinChangeMemo(amount - coin, coins, dp);

            if(res != Integer.MAX_VALUE){
                min = Math.min(min,res + 1);
            }
        }

        return dp[amount] = min;
    }
    public static int coinChangeSpaceOptTab(int amount,int coins[]){
        int dp[] = new int[amount + 1];
        Arrays.fill(dp,amount+1);
        dp[0] = 0;//0 coins required to make amount 0

        for(int coin : coins){
            for(int i=coin;i<=amount ;i++){
                dp[i] = Math.min(dp[i],dp[i - coin]+1);
            }
        }

        return dp[amount] > amount ? -1 : dp[amount];
        
    }
    public static void main(String[] args) {
        int coins[] = {1,2,5};
        int amount = 11;
        
        Integer dp[] = new Integer[amount+1];
        int result = coinChangeMemo(amount,coins,dp);
        result = result == Integer.MAX_VALUE?-1 : result;
        System.out.println(result);

        int resultSpaceOpt = coinChangeSpaceOptTab(amount,coins);
        System.out.println(resultSpaceOpt);

        System.out.println(coinChange(coins, amount));
    }
}
