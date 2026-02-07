package Recursion;
import java.util.*;
public class FriendPairingProblem2 {
    public static long fpUtil(long n,int i,long dp[]){
        if(n == 1 || n == 2){
            dp[i] = n;
            return n;
       }
       
       if(dp[i] != -1){
           return dp[i];
       }
       
       long fnm1= fpUtil(n-1,i-1,dp);
       long fnm2= (n-1)*fpUtil(n-2,i-2,dp);
       
       dp[i] = fnm1 + fnm2 ;
       
       return dp[i];
    }
    public static void main(String args[]){
        long dp[] = new long[5];
        Arrays.fill(dp,-1);

        System.out.println(fpUtil(4,4,dp));
    }
}
