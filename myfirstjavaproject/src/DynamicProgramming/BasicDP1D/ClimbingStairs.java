package DynamicProgramming.BasicDP1D;

import java.util.Arrays;

public class ClimbingStairs {
    public static int climbingStairs(int n,int dp[]){
        if(n == 0 || n == 1) return 1;

        if(dp[n] != -1){
            return dp[n];
        }

        return dp[n] = climbingStairs(n-1,dp) + climbingStairs(n-2,dp);
    }
    public static int csSpaceOptimised(int n){
        int a = 1,b = 1;

        for(int i=2;i<=n;i++){
            int temp = a+b;
            a = b;
            b = temp;
        }
        return b;
    }
    public static void main(String[] args) {
        int n = 5;
        int dp[] = new int[n+1];
        Arrays.fill(dp,-1);
        System.out.println(climbingStairs(n,dp));
        System.out.println(csSpaceOptimised(n));

    }
}
