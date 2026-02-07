package Strings;
import java.util.*;
public class Anagram2 {
    public static boolean CheckAnagram(String str1,String str2){
        str1=str1.toUpperCase();
        str2=str2.toUpperCase();
        System.out.println(str1);
        System.out.println(str2);
        if( str1.length() == str2.length()){
             //Converting string to character arrays
            char[] str1arr = str1.toCharArray();
            char[] str2arr = str2.toCharArray();
            //sorting the array of characters
            Arrays.sort(str1arr);
            Arrays.sort(str2arr);
            //Check if sorted arrays are equal
            if(Arrays.equals(str1arr, str2arr)){
                return true;
            }
        }
        return false;
    }
    public static void main(String args[]){
        String str1="Heart";
        String str2="Earth";
        System.out.println(CheckAnagram(str1, str2));
    }
}
