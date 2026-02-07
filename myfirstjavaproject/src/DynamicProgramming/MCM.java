package DynamicProgramming;
import java.util.*;
public class MCM {
    public static int mcm(int arr[],int i,int j,int dp[][]){
        if(i == j){
            return 0;
        }
        if(dp[i][j] != -1){
            return dp[i][j];
        }
        int ans = Integer.MAX_VALUE;
        for(int k=i;k<j;k++){
            int cost1 = mcm(arr,i,k,dp);
            int cost2 = mcm(arr,k+1,j,dp);
            int cost3 = arr[i-1] * arr[k] * arr[j];

            int finalCost = cost1 + cost2 + cost3;
            ans = Math.min(ans,finalCost);
        }
        return dp[i][j] = ans;
    }
    public static int mcmTab(int arr[],int n){
        int dp[][] = new int[n][n];
        for(int i=0;i<n;i++){
            dp[i][i] = 0;
        }

        for(int len = 2; len < n; len++){
            for(int i=1; i <= n-len; i++){
                int j = i + len + -1;
                dp[i][j] = Integer.MAX_VALUE;
                for(int k=i; k < j; k++){
                    int c1 = dp[i][k];
                    int c2 = dp[k+1][j];
                    int c3 = arr[i-1] * arr[k] * arr[j];

                    dp[i][j] = Math.min(dp[i][j],c1+c2+c3);
                }
            }
        }
        for(int row[] :dp){
            for(int ele:row){
                System.out.print(ele+" ");
            }
            System.out.println();
        }
        return dp[1][n-1];
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,3};
        int n = arr.length;
        int dp[][] = new int[n][n];
        for(int row[] : dp){
            Arrays.fill(row,-1);
        }
        int result = mcm(arr,1,n-1,dp);
        int resTab = mcmTab(arr,n);
        System.out.println(resTab);
        for(int row[] :dp){
            for(int ele:row){
                System.out.print(ele+" ");
            }
            System.out.println();
        }
        System.out.println(result);
    }
}
