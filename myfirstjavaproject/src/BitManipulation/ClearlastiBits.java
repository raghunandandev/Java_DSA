package BitManipulation;

public class ClearlastiBits {
    public static int clearibits(int n , int i){
        int bitmask = ((~0)<<i); // ~0 is 1111 by leftshifting it two places it will be 1100
        return n & bitmask ;  // taking & with bitmask make last i bits to 0 
    }
    public static void main(String args[]){
        System.out.println(clearibits(15,2));
    }
}
