package Pattern;
import java.util.*;
public class HollowPyramid {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        //     * 
        //    * * 
        //   *   * 
        //  *     *
        // * * * * *
        int n=sc.nextInt();
        int nol=1,i,j,sp=n-1,st=1,insp=1;
        while(nol<=n){
            for(i=0;i<sp;i++){
                System.out.print(" ");
            }
            if(nol<n) {
                System.out.print("*");
            }
            if(nol<n && nol>1){
                for(j=0;j<insp;j++){

                    System.out.print(" ");
                }
                System.out.print("*");

            }
            else if(nol==n){
                for(j=0;j<=st;j++){
                    System.out.print("* ");
                }
            }
            System.out.println();
            st++;
            sp--;
            insp+=2;
            nol++;
        }
        sc.close();
    }
}
