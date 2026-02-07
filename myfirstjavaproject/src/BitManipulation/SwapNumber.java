package BitManipulation;

public class SwapNumber {
    public static void Swap(int x ,int y ){
        // Bitwise XOR result 0 if both bits are same
        x = x^y; // (1010) ^ (0101) = 1111
        y = y^x; // y ^ x ^ y = 0 ^ x = x 
        x = x^y; // x ^ y ^ x = 0 ^ y = y
        System.out.println("x="+x +" y="+y);
    }
    public static void main(String args[]){
        int x=10;
        int y=5;
        Swap(x,y);
    }
}
