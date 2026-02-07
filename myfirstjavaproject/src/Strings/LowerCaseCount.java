package Strings;
import java.util.*;
public class LowerCaseCount {
    public static int CountLC(String str){
        //With function Character.isLowerCase(<char>)
        int count=0;
        for(int i=0;i<str.length();i++){
            if(Character.isLowerCase(str.charAt(i))){
                count++;
            }
        }
        //Without using inbuilt function
        int count2=0;
        for(int i=0;i<str.length();i++){
            if((int)str.charAt(i)>= 97 && (int)str.charAt(i)<= 122){
                count2++;
            }
        }
        System.out.println(count2);
        return count;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter String :");
        String str=sc.nextLine();
        System.out.println("Number of lowercase letters : "+CountLC(str));
        sc.close();
        String str2="Hello Dud relevent";
        System.out.println(str2.replace('D','v'));
        System.out.println(str2.replace('v','d'));
    }
}
