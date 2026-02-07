package Strings;
import java.util.*;
public class ShortestPath {
    public static void Path(String str){
        int x=0,y=0;
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)=='E'){
                x++;
            }
            else if(str.charAt(i)=='W'){
                x--;
            }
            else if(str.charAt(i)=='N'){
                y++;
            }
            else if(str.charAt(i)=='S'){
                y--;
            }
        }
        double sp=Math.sqrt(x*x+y*y);
        System.out.print("Shortest path is : "+sp);
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String direction=sc.next();
        Path(direction);
    }
}
