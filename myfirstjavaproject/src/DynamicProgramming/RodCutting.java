package DynamicProgramming;

import java.util.Arrays;

public class RodCutting {
    public static int cutRodMemo(int price[],int n,int totalLen,int dp[][]){
        if(n == 0 || totalLen == 0){
            return 0;
        }
        if(dp[n][totalLen] != -1){
            return dp[n][totalLen];
        }
        if(n <= totalLen){
            return dp[n][totalLen] = Math.max(price[n-1] + cutRodMemo(price,n,totalLen - n,dp),cutRodMemo(price,n-1,totalLen,dp));
        }else{
            return dp[n][totalLen] = cutRodMemo(price,n-1,totalLen,dp);
        }
    }
    public static int cutRod(int[] price) {
        // code here
        
        int n = price.length;
        int totalLen = n;
        
        int dp[][] = new int[n+1][totalLen+1];
        for(int arr[]:dp){
            Arrays.fill(arr,-1);
        }
        return cutRodMemo(price,n,totalLen,dp);
    }
    public static void main(String[] args) {
        int price[] = {1,10,3,1,3,1,5,9};
        System.out.println(cutRod(price));
    }
}
