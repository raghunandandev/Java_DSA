package BitManipulation;

public class UpCaseToLwCase {
    public static void uptolw(){
        // ASCII Value for Space =32 and binary value is 0010 0000
        // ASCII Value for 'A' = 65  and binary value is 0100 0001
        // AsCII Value for 'a' = 97  and binary value is 0110 0001
        // ASCII Value for Space =32 and binary value is 0010 0000
        // ASCII Value for 'B' = 66  and binary value is 0100 0010
        // ASCII Value for 'b' = 98  and binary value is 0110 0010

        // if we take A | ' ' = a

        for (char ch = 'A' ; ch<='Z' ; ch++){
            System.out.println((char)(ch | ' '));
        }
    }
    public static void main(String args[]){
        uptolw();
    }
}
