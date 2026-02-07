package Basicsofjava;

public class DecToBin {
    public static void dectobin(int n){
        int pow=0;
        int bin=0;
        
        while(n!=0){
            bin+=(n%2)*(int)Math.pow(10, pow);
            n/=2;
            pow++;
        }
        
        System.out.print(bin);
    }
    public static void main(String args[]){
        dectobin(10);
    }
}
