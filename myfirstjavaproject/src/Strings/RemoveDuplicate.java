package Strings;

public class RemoveDuplicate {
    public static String removeDuplicate(String str , StringBuilder newstr , boolean map[]){
        for(int i=0;i<str.length();i++){
            
            if(map[str.charAt(i) - 'a' ] == false){  // checking true or false at the index of character
                newstr.append(str.charAt(i));
                map[str.charAt(i) - 'a'] = true;
            }
           
        }
        return newstr.toString();
    }
    public static void main(String args[]){
        boolean map[]=new boolean[26];
        StringBuilder newstr = new StringBuilder("");
        String str = "hhhhhhhhhhhheellloooo";
        System.out.println(removeDuplicate(str, newstr, map));
    }
}
