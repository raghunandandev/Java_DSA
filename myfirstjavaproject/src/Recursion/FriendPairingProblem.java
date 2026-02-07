package Recursion;

public class FriendPairingProblem {
    public static int fndpr(int n){
        if(n==1 || n==2) return n ;
        int fnm1 = fndpr(n-1);
        int fnm2 = (n-1)*fndpr(n-2);
        //return fndpr(n-1) + (n-1)*fndpr(n-2);
        return fnm1 + fnm2 ;
    }
    public static void main(String[] args) {
        
        System.out.println(fndpr(5));
    }
}
