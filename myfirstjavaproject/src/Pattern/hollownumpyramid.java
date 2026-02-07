package Pattern;

public class hollownumpyramid {
    public static void main(String args[]) {
        int i, j;
        int n=5;
        int nol = 1, sp = n - 1, isp = 0;
        while (nol <= n) {
            //System.out.print("1");
            for (i = 0; i < sp; i++) {
                System.out.print(" ");
            }
            if(nol!=n) System.out.print("1");
            if(nol!=n){
                 for (j = 0; j < isp; j++) {
                System.out.print(" ");
                 }
            }
            if(nol!=1 && nol!=n) System.out.print(nol) ;
            if(nol==n){
                for(i=1;i<=nol;i++){
                    System.out.print(i+" ");
                }
            }
            System.out.println();
            nol++;
            sp--;
            isp = isp + 2;
        }
    }

    // public static void main(String[] args) {
    //     hollowpyramid(5);
    // }
}
