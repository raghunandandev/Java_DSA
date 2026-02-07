package BitManipulation;
public class Getithbit {
    public static int GetithBit(int n,int i){
        int bitmask=(1<<i); // 0100
        return (n & bitmask); // we are using & because if ith bit is 1 then it return 1 and if ith bit is 0 then it return zero
        // 0100 & 0100
    }
    public static void main(String args[]){
        System.out.println(GetithBit(15,2));
    }
}
