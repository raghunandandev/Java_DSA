package Queue;
import java.util.*;
public class MinTimeToFillNSlots{

    private static void minTime(int[] arr, int n, int k) {
        Queue<Integer> q = new LinkedList<>();
        boolean visited[] = new boolean[n+1];

        for(int i=0;i<k;i++){
            q.offer(arr[i]);
            visited[arr[i]] = true;
        }
        int time = 0;

        while(q.size() > 0){
            int len = q.size();
            for(int i=0;i<len;i++){
                int curr = q.poll();

                if(curr - 1 >= 1 && !visited[curr-1]){
                    q.offer(curr-1);
                    visited[curr-1] = true;
                }

                if(curr + 1 <= n && !visited[curr+1]){
                    q.offer(curr+1);
                    visited[curr+1] = true;
                }
            }
            time++;
        }
        time--;
        System.out.println("time : "+time);

    }
    public static void main(String[] args) {
        int N = 6;
        int arr[]={2,6};
        int k=2;

        minTime(arr,N,k);
    }
        
           
        
            
}