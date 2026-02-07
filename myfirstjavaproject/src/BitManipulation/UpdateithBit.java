package BitManipulation;

public class UpdateithBit {
    public static int clearithbit(int n , int i){
        int bitmask=~(1<<i);
        return (n & bitmask);
    }
    public static int updateithbit(int n, int i ,int newbit){
        n=clearithbit(n,i);
        int bitmask = newbit<<i; // if newbit is 1 it will update value at ith position to 1 and to 0 if newbit is 0
        return n | bitmask;
    }
    public static void main(String args[]){
        System.out.println(updateithbit(10,2,1));
    }
}
