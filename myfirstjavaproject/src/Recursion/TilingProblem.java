package Recursion;

public class TilingProblem {
    public static int tilingprob(int n){
        if(n==0 || n==1){
            return 1 ;
        }

        // Setting vertical tiles
        int fnm1 = tilingprob(n-1);
        
        // Setting horizontal tiles
        int fnm2 = tilingprob(n-2);

        int totalWays = fnm1 + fnm2 ;

        return totalWays ;
    }
    public static void main(String[] args) {
        System.out.println("Total number of ways are: "+tilingprob(5));
    }
}
