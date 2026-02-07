package BitManipulation;

public class SetithBit {
    public static int setithbit(int n , int i ){
        // to set bit means that set 1 at ith position
        // for this we will use | , with (1<<i) if there is 0 it will make 1 and 1 if already there is one
        int bitmask=(1<<i);
        return (n | bitmask);
    }
    public static void main(String args[]){
        System.out.println(setithbit(10,2));
    }
}
