package Regex;

import java.util.regex.Pattern;
public class Demo{
    public static void main(String args[]){
        // boolean res = Pattern.matches("geeksforge*ks", "geeksforgeeks");
        // System.out.println(res);
        // boolean res = Pattern.matches("geeks.[0-9]", "geeks98");
        // System.out.println(res);
        boolean res = Pattern.matches("^[a-zA-Z0-9._$]+@[a-zA-Z]+\\.[a-z]{3}$", "abc$.@gmailcom");
        System.out.println(res);
    }
}