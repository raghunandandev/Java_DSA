package BitManipulation;

public class FastExponentiation {
    public static int fastexpo(int n , int pow ){
        int ans = 1 ;
        int a = n ;
        // 5 raised to power 3  n=5 and pow = 3
        while (pow > 0) {
            if( (pow & 1 ) != 0 ){ // power is converted to bits
                ans = ans * a ;
            }
            a = a * a ;
            pow = pow >> 1 ;
        }
        return ans;
    }
    public static void main(String args[]){
        System.out.println(fastexpo(10,3));
    }
}
