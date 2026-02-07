package Pattern;
import java.util.*;
public class Butterfly {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int i,j,k;
        int nol=1,sp=2*n-2,st=1;
        while(nol<=2*n){
            for(i=0;i<st;i++){
                System.out.print("* ");
            }
            for(j=0;j<sp;j++){
                System.out.print("  ");
            }
            for(i=0;i<st;i++){
                System.out.print("* ");
            }
            System.out.println();
            if(nol<n)
            {
                st++;
                sp=sp-2;
                
            }
            else if(nol>n){
                st--;
                sp=sp+2;
                
            }
            nol++;
        }
    }
}
