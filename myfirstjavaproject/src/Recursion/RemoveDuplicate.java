package Recursion;

public class RemoveDuplicate {
    public static void removeDuplicate(String str , StringBuilder newstr , boolean map[],int i){
        if(i==str.length()){
            System.out.println(newstr);
            return;
        }
            
        if(map[str.charAt(i) - 'a' ] == false){  // checking true or false at the index of character
            newstr.append(str.charAt(i));
            map[str.charAt(i) - 'a'] = true;
        }
        removeDuplicate(str, newstr, map,i+1);
        
        
    }
    public static void main(String args[]){
        boolean map[]=new boolean[26];
        StringBuilder newstr = new StringBuilder("");
        String str = "hhhhhhhhiihhhheellloooo";
        removeDuplicate(str, newstr, map,0);
    }
}
