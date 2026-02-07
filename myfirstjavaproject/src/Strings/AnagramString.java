package Strings;
import java.util.*;
public class AnagramString {
    public static boolean CheckAnagram(String str1,String str2){
        //race and care are anagrams 
        //heart and earth
        int count = 0;
        for(int i=0;i<str1.length();i++){
            for(int j=0;j<str2.length();j++){
                if(str1.charAt(i)==str2.charAt(j)){
                    count++;
                    break;
                }
            }
        }
        if(count == str2.length()) return true;
        return false;
    }
    public static void main(String args[]){
        String str1="eartheee";
        
        String str2="hearthh";
        System.out.print(CheckAnagram(str1,str2));
    }
}
