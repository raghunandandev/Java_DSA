package BitManipulation;

public class NumPowOfTwo {
    public static boolean check(int n){
        if((n & (n-1)) == 0 ){  // for n=16 (10000 & 01111) it will result 0 this is applied to all other powers of two
            return true;
        }
        return false;
    }
    public static void main(String args[]){
        System.out.println(check(16));
        System.out.println(check(10));
    }
}
