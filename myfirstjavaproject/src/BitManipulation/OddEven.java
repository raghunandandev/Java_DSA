package BitManipulation;
public class OddEven{
    public static void OddEvenBit(int n){
        int BitMask=(1<<0);
        if((n & BitMask) == 0){
            System.out.print("Even");
        }
        else{
            System.out.println("odd");
        }
    }
    public static void main(String[] args) {
        OddEvenBit(1111111111);
        
    }
}