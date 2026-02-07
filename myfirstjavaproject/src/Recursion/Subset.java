package Recursion;

public class Subset {
    public static void subset(String str , String ans , int i){
        if(i==str.length()){
            System.out.println(ans);
            return;
        }
        subset(str,ans+str.charAt(i),i+1); //yes

        subset(str, ans, i+1); //no
    }
    public static void main(String[] args) {
        String str = "abc" ;
        subset(str, " " ,0);
    }
}
