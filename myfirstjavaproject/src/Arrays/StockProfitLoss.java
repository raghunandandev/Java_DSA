package Arrays;
import java.util.*;
public class StockProfitLoss {
    public static int ProftLoss(int[] prices){
        int BuyPrice=Integer.MAX_VALUE;
        int max_profit=0;
        for(int i=0;i<prices.length;i++){
            if(BuyPrice<prices[i]){//when buyprice is less than current price
                //than This is the case of profit
                int profit=prices[i]-BuyPrice;
                max_profit=Math.max(max_profit, profit);
            }
            else{
                BuyPrice=prices[i];
            }
        }
        if(max_profit<=0){
            return 0;
        }
        return max_profit;
    }
    public static void main(String[] args) {
        int[]prices={7,1,5,3,6,4};
        // int[]prices={7,5,4,3,2,1};
        System.out.println("Max Profit is :"+ProftLoss(prices));
    }
}
