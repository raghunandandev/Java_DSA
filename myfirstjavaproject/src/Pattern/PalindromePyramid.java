package Pattern;

public class PalindromePyramid {
    public static void Palindrome(int n){
        int sp=n-1,st=1,i,j,nol=1;
        while(nol<=n){
            for(i=1;i<=sp;i++){
                System.out.print(" ");
            }
            int k=nol;
            for(j=1;j<=st;j++){
                if(j<=st/2) {
                    System.out.print(k);
                    k++;
                }
                else {
                    System.out.print(2*st-k);
                    k++;
                }
            }
            System.out.println();
            st=st+2;sp--;nol++;
        }
    }
    public static void main(String[] args) {
        Palindrome(5);
    }
    
}
