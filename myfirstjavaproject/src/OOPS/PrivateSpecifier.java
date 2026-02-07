package OOPS;
import java.util.*;
public class PrivateSpecifier {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        BankAccount b1 = new BankAccount();
        System.out.print("Enter Username :");
        b1.username=sc.nextLine();
        System.out.print("Set Password :");
        b1.setPswd(sc.nextLine());
        System.out.println("Username and Password is :");
        System.out.println(b1.username);
        System.out.println(b1.getpswd());
        
    }

    //static class BankAccount{
    //     String username;
    //     String pswd;

    //     void setPswd(String pswd){
    //         this.pswd = pswd ;
    //     }
    //     String getpswd(){
    //         return this.pswd;
    //     }

    // }
}
class BankAccount{
    String username;
    private String pswd;

    void setPswd(String pswd){
        this.pswd = pswd ;
    }
    String getpswd(){
        return this.pswd;
    }

}
