package Pattern;
import java.util.*;
public class Diamond {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        //    * 3sp 1st nol1
        //   *** 2sp 3st nol2
        //  ***** 1sp 5st nol3
        // ******* 0sp 7st nol4
         // *****  1sp 5st nol5
         //  *** 2sp 3st nol6
         //   * 3sp 1st nol7
        int i,j,nol=1,st=1,sp=n-1;
        while(nol<=2*n-1){
            for(i=0;i<sp;i++){
                System.out.print("  ");

            }
            for(j=0;j<st;j++){
                System.out.print("* ");
            }
            System.out.println();
            if(nol<n){
                sp--;st+=2;
            }
            else{
                sp++;st-=2;
            }
            nol++;
        }
    }
}
