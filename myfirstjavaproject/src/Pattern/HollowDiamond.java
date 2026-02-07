package Pattern;
import java.util.*;
public class HollowDiamond {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int i,j,osp=n-1,isp=0,nol=1;
        while(nol<=2*n-1){
            for(i=0;i<osp;i++){
                System.out.print(" ");
            }
            
            if(nol<2*n-1)System.out.print("*");
            for(j=0;j<isp;j++){
                System.out.print(" ");
            }
            if( nol > 1 ) System.out.print("*");
            System.out.println();
            if(nol<n){
                osp--;
                isp+=2;
            }
            else{
                osp++;
                isp-=2;
            }
            nol++;
        }
    }
}
