package Pattern;
import java.util.*;

public class NumberPyramid {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        //     1 
        //    2 2
        //   3 3 3
        //  4 4 4 4
        // 5 5 5 5 5
        int n=sc.nextInt();
        int nol=1,i,j,sp=n-1,st=1;int k=1;
        while(nol<=n){
            for(i=0;i<sp;i++){
                System.out.print(" ");

            }
            for(j=1;j<=st;j++){

                if(j%2!=0) System.out.print(k);
                else System.out.print(" ");
            }
            System.out.println();
            st+=2;sp--;k++;
            nol++;
        }
    }    
}
