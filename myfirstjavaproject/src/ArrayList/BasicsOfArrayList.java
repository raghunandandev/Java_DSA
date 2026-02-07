package ArrayList;
import java.util.*;
import java.util.ArrayList;
public class BasicsOfArrayList {
    public static void main(String args[]){
        ArrayList<Integer> list = new ArrayList<>();

        list.add(22);
        list.add(2);
        list.add(1);
        list.add(9);
        System.out.println(list);
        list.remove(2);
        System.out.println(list.contains(2));
        System.out.println(list);
        
        System.out.println(list.get(2));

        list.set(2,10);
        System.out.println(list);
        Collections.sort(list);
        System.out.println(list);

        Collections.sort(list,Comparator.reverseOrder());
        System.out.println(list);

        //list.toArray();
        //list.toString();
        System.out.println(list.toString());

        
        //Creating a 2d ArrayList
        ArrayList<ArrayList<Integer>> mList = new ArrayList<>();

        ArrayList<Integer> sList1 = new ArrayList<>();
        sList1.add(1);
        sList1.add(2);
        sList1.add(3);

        ArrayList<Integer> sList2 = new ArrayList<>();
        sList2.add(0);
        sList2.add(4);

        ArrayList<Integer> sList3 = new ArrayList<>();
        sList3.add(5);
        sList3.add(6);
        sList3.add(7);

        // Adding the subLists in main ArrayList
        mList.add(sList1);
        mList.add(sList2);
        mList.add(sList3);
        System.out.println(mList);

        // Traversing in 2d ArrayList
        for(int i=0;i<mList.size();i++){
            ArrayList<Integer> tList = mList.get(i);
            for(int j=0;j<tList.size();j++){
                System.out.print(tList.get(j)+" ");
            }
            System.out.println();

        }

    }
}
