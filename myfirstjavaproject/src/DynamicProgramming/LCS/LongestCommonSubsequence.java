package DynamicProgramming.LCS;
import java.util.*;
public class LongestCommonSubsequence {
    public static int lcsMemo(String s1,String s2,int n,int m,int dp[][]){
        if(n <= 0 || m <= 0) return 0;

        if(dp[n][m] != -1) return dp[n][m];

        if(s1.charAt(n-1) == s2.charAt(m-1)){
            return dp[n][m] = 1 + lcsMemo(s1, s2, n-1, m-1, dp);
        }else{
            int incS1 = lcsMemo(s1, s2, n, m-1, dp);
            int incS2 = lcsMemo(s1, s2, n-1, m, dp);

            return dp[n][m] = Math.max(incS1,incS2);
        }
    }
    public static int lcsTab(String s1,String s2,int n,int m,int dp[][]){

        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                if(s1.charAt(i-1) == s2.charAt(j-1)){
                    dp[i][j] = 1 + dp[i-1][j-1];
                }else{
                    dp[i][j] = Math.max(dp[i][j-1],dp[i-1][j]);
                }
            }
        }

        return dp[n][m];
    }
    public static int lcsSpaceOptimized(String s1, String s2, int n, int m){
        int prev[] = new int[n+1];
        int curr[] = new int[n+1];

        for(int i=1;i<=m;i++){
            for(int j=1;j<=n;j++){
                if(s1.charAt(j-1) == s2.charAt(i-1)){
                    curr[j] = 1 + prev[j-1];
                }else{
                    curr[j] = Math.max(curr[j-1], prev[j]);
                }
            }
            // for(int ele : prev){
            //     System.out.print(ele+" ");
            // }
            // System.out.println();
            prev = curr;
            curr = new int[n+1];
        }
        
        return prev[n];

    }
    public static void lcs(String s1,String s2,int n,int m){
        //Recursion with memoization 2D dp
        int dp[][] = new int[n+1][m+1];

        for(int row[]:dp){
            Arrays.fill(row,-1);
        }

        int lcsMemoLen = lcsMemo(s1,s2,n,m,dp);
        System.out.println(lcsMemoLen);

        for(int row[]:dp){
            Arrays.fill(row,0);
        }

        int lcsTabLen = lcsTab(s1,s2,n,m,dp);
        System.out.println(lcsTabLen);

        int lcsSpaceOpt = lcsSpaceOptimized(s1,s2,n,m);
        System.out.println(lcsSpaceOpt);
    }

    public static void main(String[] args) {
        String s1 = "abcde";
        String s2 = "ace";

        lcs(s1,s2,s1.length(),s2.length());
        
    }
}
