package BitManipulation;

public class ClearithBit {
    public static int clearithbit(int n , int i ){
        // 1111 & 1011
        // 1<<2 =  0100  
        // ~(0100) = 1011 it will act as bitmask
        
        int bitmask=(~(1<<i));
        return n & bitmask ;

    }
    public static void main(String args[]){
        System.out.println(clearithbit(15,2));
    }
}
