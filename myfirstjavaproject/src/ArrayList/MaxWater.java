package ArrayList;
import java.util.ArrayList;
public class MaxWater {
    public static int maxWater(ArrayList<Integer> height){
        int mxW=0;
        //solving it by 2 pointer approach
        int i=0;
        int j=height.size()-1;
        while(i<j){
            int ht=Math.min(height.get(i),height.get(j));
            int width=j-i;
            int currWater=ht*width;
            if(mxW<currWater){
                mxW=currWater;
                i++;
            }else{
                j--;
            }
        }
        return mxW;

    }
    public static void main(String args[]){
        ArrayList<Integer> height = new ArrayList<>();
        height.add(1);
        height.add(8);
        height.add(6);
        height.add(2);
        height.add(5);
        height.add(4);
        height.add(8);
        height.add(3);
        height.add(7);

        System.out.println("Maximum water stored in container is "+maxWater(height));
    }
}
