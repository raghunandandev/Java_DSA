package Recursion;
import java.io.*;
import java.util.*;

    //{ Driver Code Starts


class tilingProblem2GFG{
    public static void main(String args[]) throws IOException {
        BufferedReader read =
            new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(read.readLine());
        while (t-- > 0) {
            int n = Integer.parseInt(read.readLine());

            Solution ob = new Solution();
            System.out.println(ob.numberOfWays(n));
        }
    }
}
// } Driver Code Ends




class Solution {
    public int numberOfWaysUtil(int n,int dp[]) {
        if(n==0 || n==1){
            dp[n]=1;
            return 1;
        }
        if(dp[n] != -1){
            return dp[n];
        }
        
        //vertical tiling
        int nV=numberOfWaysUtil(n-1,dp);
        //horizontal tiling
        int nH=numberOfWaysUtil(n-2,dp);
        int totWays=nV+nH;
        dp[n]=totWays;
        return dp[n];
    }
    
    public int numberOfWays(int n){
        int dp[]=new int[n+1];
        Arrays.fill(dp,-1);
        int result = numberOfWaysUtil(n,dp); 
        result %= (int)Math.pow(10.0,9.0) +7;
        return result;
    }
}

