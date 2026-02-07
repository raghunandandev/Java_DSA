package OOPS;

public class PrivateAccess {
    
    public static void main(String args[]){
        PrivateC obj =new PrivateC();
        //obj.data();   // Uncomment to check result
    }
}
class PrivateC{
    private void data(){
       System.out.println("I am a private method");
   }
}

