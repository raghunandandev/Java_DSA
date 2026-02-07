package DynamicProgramming;
import java.util.*;

public class MinimumPartitioning {
    public static int minPart(int nums[],int n){
        int sum = 0;
        for(int ele : nums){
            sum += ele;
        }

        int W = sum / 2;
        int dp[][] = new int[n+1][W+1];

        for(int i=1;i<=n;i++){
            int val = nums[i-1];
            int wt = nums[i-1];
            for(int j=1;j<=W;j++){
                if(wt <= j){
                    int include = val + dp[i-1][j-wt];
                    int exclude = dp[i-1][j];
                    dp[i][j] = Math.max(include,exclude);
                }else{
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        int sum1 = dp[n][W];
        int sum2 = sum - sum1;
        return Math.abs(sum1 - sum2);

    }
    public static void main(String[] args) {
        int nums[] = {1,5,11,5};
        int n = nums.length;

        int res = minPart(nums,n);
        System.out.println(res);
    }
}
