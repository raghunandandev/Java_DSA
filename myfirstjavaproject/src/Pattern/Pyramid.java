package Pattern;
import java.util.*;
public class Pyramid {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        //    *
        //   ***
        //  *****
        // *******    
        int n=sc.nextInt();
        int i,j,nol=1,sp=n-1,st=1;
        while(nol<=n){
            for(i=0;i<sp;i++){
                System.out.print("  ");
            }
            for(j=0;j<st;j++){
                System.out.print("* ");
            }
            System.out.println();
            sp--;st=st+2;nol++;

        }

    }

}
