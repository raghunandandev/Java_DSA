package Basicsofjava;

public class SumofDigits {
    public static int sum(int n){
        int sum=0;
        while(n!=0){
            sum+=n%10;
            n/=10;
        }
        return sum;
    }
    public static void main(String args[]){
        System.out.print(sum(12345));
    }
}
