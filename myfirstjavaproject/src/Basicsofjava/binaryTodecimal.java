package Basicsofjava;

public class binaryTodecimal {
    public static int BinToDec(int n){
        int dec=0;
        double power=0.0;
        while(n!=0){
            dec=dec+((n%10)*(int)Math.pow(2.0,power));
            n=n/10;
            power++;
        }
        return dec;
    }
    public static void main(String args[]){
        System.out.print(BinToDec(100));
    }
}
