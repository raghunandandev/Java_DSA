package Arrays;

public class SubarrayPrefix {
    public int maxSubArray(int[] nums) {
        //solving it using prefix array
        int max_sum = Integer.MIN_VALUE;
        int prefix[] = new int[nums.length];
        int arrSum =0;

        //calculating prefix array
        prefix[0]=nums[0];
        for(int i=1;i<prefix.length;i++){
            prefix[i] = nums[i] + prefix[i-1];

        }

        for(int i=0 ; i<prefix.length ;i++)
        {
            for(int j=i ; j<prefix.length ;j++){
                arrSum = i==0 ? prefix[j] : prefix[j] - prefix[i-1] ;
                 if(max_sum<arrSum ){
                    max_sum = arrSum;
                 }
            }
        }
        return max_sum ;
    }
} 
