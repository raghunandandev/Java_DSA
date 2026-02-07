package BitManipulation;

public class CountSetBit {
    public static int countsetbit(int n) {
        int count = 0;
        while (n > 0) {
            if ((n & 1) != 0) { // checking least significant bit is 0 or 1
                count++;
            }
            n = n >> 1;
        }
        return count;
    }

    public static void main(String args[]) {
        System.out.println(countsetbit(15));
    }
}
