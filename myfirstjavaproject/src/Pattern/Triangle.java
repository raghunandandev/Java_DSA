package Pattern;
import java.util.*;
public class Triangle {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int st=1,sp=n-1;
        int nol=1,i,j;
        while(nol<=n){
            for(i=0;i<sp;i++){
                System.out.print("  ");
            }
            for(j=0;j<st;j++){
                System.out.print("* ");
            }
            System.out.println();
            nol++;
            sp--;
            st++;
        }

    }    
}
