package DynamicProgramming;

import java.util.Arrays;

public class StringConversion {
    public static int strConversion(String s1,String s2,int n,int m,int dp[][]){
        if(n == 0 && m == 0){
            return 0;
        }else if(n == 0 && m > 0){
            return m;
        }else if(n > 0 && m == 0){
            return n;
        }
        if(dp[n][m] != -1){
            return dp[n][m];
        }

        if(s1.charAt(n-1) == s2.charAt(m-1)){
            return dp[n][m] = strConversion(s1, s2, n-1, m-1, dp);
        }else{
            int insert = 1 + strConversion(s1, s2, n, m-1, dp);
            int delete = 1 + strConversion(s1, s2, n-1, m, dp);
            
            return dp[n][m] = Math.min(insert,delete);
        }
    }
    public static void main(String[] args) {
        String s1 = "abcdef";
        String s2 = "aceg";
        int n = s1.length();
        int m = s2.length();

        int dp[][] = new int[n+1][m+1];
        for(int arr[] : dp){
            Arrays.fill(arr,-1);
        }

        int count = strConversion(s1,s2,n,m,dp);
        System.out.println("Total Operations : "+count);
    }
}
