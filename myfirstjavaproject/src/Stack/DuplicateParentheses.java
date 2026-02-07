package Stack;
import java.util.*;
public class DuplicateParentheses {
    public static boolean duplicateString(String str){
        Stack<Character> s = new Stack<>();
        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            if(ch!=')'){
                s.push(ch);
            }
            else if(ch==')'){
                int count =0;
                while(s.peek()!='('){
                    s.pop();
                    count++;
                }
                s.pop();
                if(count<1){
                    return true;
                }

            }

        }
        return false;
    }
    public static void main(String args[]){
        String str = "((a+b)+(c+d)+((e+f)))";
        System.out.println(duplicateString(str));

    }
    
}
