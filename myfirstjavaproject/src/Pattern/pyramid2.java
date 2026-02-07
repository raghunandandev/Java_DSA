package Pattern;

public class pyramid2 {
    public static void main(String[] args) {
        
    
        int n=5,nol=1,i,j,sp=n-1;
        while(nol<=n){
            for(i=0;i<sp;i++){
                System.out.print(" ");
            }
            for(j=1;j<=nol;j++){
                System.out.print(nol+" ");
            }
            System.out.println();
            nol++;
            sp--;
        }
        for(i=1;i<=n;i++){
            for(j=0;j<2*i-1;j++){
                if(j%2==0)
                    System.out.print(i);
                else System.out.print(" ");    
            }
            System.out.println();
        }
    }
}
