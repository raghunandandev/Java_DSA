package Strings;

public class BinAddition {
    public static String addBinary(String a, String b) {
        
        int aLen = a.length();
        int bLen = b.length();
        if(aLen != bLen){
           int diff = aLen - bLen;
           String add="";
           if(diff > 0){
                for(int i=0 ;i<diff ;i++){
                    add+="0";
                }
                b=add.concat(b);
           }else{
                for(int i=0; i<(-diff) ;i++){
                    add+="0";
                }
                a=add.concat(a);
           }
        }

        //StringBuilder carry= new StringBuilder("0");
        String carry = "0";
        StringBuilder str = new StringBuilder("");
        int idx = a.length()-1;
        while(idx >= 0){
            if(carry == "0"){
                if(a.charAt(idx) == '0' && b.charAt(idx) == '0'){
                    str.insert(0,"0");
                }else if(a.charAt(idx) == '0' && b.charAt(idx) == '1'){
                    str.insert(0,"1");
                }else if(a.charAt(idx) == '1' && b.charAt(idx) == '0'){
                    str.insert(0,"1");
                }else if(a.charAt(idx) == '1' && b.charAt(idx) == '1'){
                    str.insert(0,"0");
                    carry = "1";
                }
            }else if(carry == "1"){
                if(a.charAt(idx) == '0' && b.charAt(idx) == '0'){
                    str.insert(0,"1");
                    carry = "0";
                }else if(a.charAt(idx) == '0' && b.charAt(idx) == '1'){
                    str.insert(0,"0");
                    carry = "1";
                }else if(a.charAt(idx) == '1' && b.charAt(idx) == '0'){
                    str.insert(0,"0");
                    carry = "1";
                }else if(a.charAt(idx) == '1' && b.charAt(idx) == '1'){
                    str.insert(0,"1");
                    carry = "1";
                }
            }
            
        }
        if(carry == "1"){
            str.insert(0,"1");
        }
       
       return str.toString();
    }
    public static void main(String[] args) {
        System.out.println(addBinary("0","0"));
    }
}
