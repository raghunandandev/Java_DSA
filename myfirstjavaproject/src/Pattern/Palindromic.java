package Pattern;
import java.util.*;
public class Palindromic {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        //     1
        //    212
        //   32123
        //  4321234
        // 543212345
        int sp=n-1,st=1,nol=1,i,k=1;
        while(nol<=n){
            for(i=0;i<sp;i++){
                System.out.print(" ");
            }
            int curr_num=nol;
            for(int j=0;j<st;j++){
                System.out.print(curr_num);
                if(j<st/2){
                    curr_num--;
                }
                else{
                    curr_num++;
                }

            }
            System.out.println();
            k++;sp--;st+=2;nol++;
        }
    }
}
