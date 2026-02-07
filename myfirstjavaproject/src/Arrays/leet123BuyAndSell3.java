package Arrays;

import java.util.Arrays;
import java.util.Collections;
import java.util.Stack;

public class leet123BuyAndSell3 {
     public int maxProfit(int[] prices) {
        Stack<Integer> s = new Stack<>();
        int i= prices.length -1;
        int ic=i;
        s.push(0);
        
        for(int j=prices.length-2 ; j>=0 ;j--){
            if(i==ic){
                if(prices[i]-prices[j] >=0 && i==(j+1) && s.peek()!=0){
                    s.push(prices[i]-prices[j]);
                }
                else if(prices[i]-prices[j] >= s.peek()){
                    s.pop();
                    s.push(prices[i] - prices[j]);
                    ic=i;
                }
                
                // else if(prices[j] < prices[i]){
                //     for(int v = j ;v>=1 ;v--){
                //         if(prices[v-1]>=prices[j]){
                //             i=j;
                //         }
                //         if(prices[v] < prices[v-1]){
                //             i=j;
                //         }
                //     }
                // }
                
                else{
                    i=j;
                }
            }else{
                
                if(prices[i]-prices[j]>=0) {
                    s.push(prices[i] - prices[j]);
                    
                }
                else if(prices[j] > prices[i]){
                    i=j;
                }
                
                 ic=i;
            }
        }
        int len = s.size();
        Integer result[] = new Integer[len];
        int profit =0;
        int count = 0;
        int j=0;
        while(!s.isEmpty()){
            result[j] = s.pop();
            j++;
        }
        Arrays.sort(result,Collections.reverseOrder());
        if(result.length ==1 )
        {
            return result[0];
        }
        for(j= 0; j<2 ;j++){
            profit+=result[j];
        }

        return profit;
    }
}
