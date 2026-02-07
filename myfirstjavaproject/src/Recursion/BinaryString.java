package Recursion;

public class BinaryString {
    public static void binaryString(int n,String lastPlace , String newStr){
        if(n == 0){
            System.out.println(newStr);
            return;
        }
        binaryString(n-1, "0",newStr+"0");
        
        //to print binary String without consecutive ones
        //add 1 to newStr only if last place was 0

        if(lastPlace == "0") binaryString(n-1, "1", newStr+"1");
    }
    public static void main(String args[]){
        binaryString(4,"0","");
    }
}
