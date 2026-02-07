package Recursion;
import java.util.*;
public class FriendPairingIterative {
    public static long fpIterative(int n){
        long dp[] = new long[n+1];
        dp[1]=1;
        dp[2]=2;

        for(int i=3;i<=n;i++){
            dp[i] = (dp[i-1] + (i-1)*dp[i-2] )%1000000007;

        }
       
        return dp[n];
    }
    public static void main(String args[]){
        long ans = fpIterative(6569);
        System.out.println(ans);
    }
}
