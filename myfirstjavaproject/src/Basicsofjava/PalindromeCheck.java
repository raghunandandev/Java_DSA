package Basicsofjava;

public class PalindromeCheck {
    public static boolean PalindromeChk(int n){
        int rev=0;//12321
        int num=n;
        while(n!=0){
            rev*=10;
            rev+=(n%10);
            n/=10;
        }
        if(num==rev){
            return true;
        }
        return false;
        
    }
    public static void main(String args[]){
        System.out.print(PalindromeChk(125898521));
    }
}
