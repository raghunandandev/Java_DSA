package OOPS.Encapsulation;

public class Main {
    public static void main(String[] args) {
        ContactInfo user1 = new ContactInfo(1111,"Radhe", "Delhi", "Radhe@4334", "radhe@gmail.com");
        //System.out.println(user1.name);
        //System.out.println(user1.pswd); We cannot have access to this private declared variable 
        //we need getter and setter to access and set private declared variable
        //user1.name="Mohan";
        //user1.email="Mohan@gmail.com";we cannot set private variable directly
        //as their access is limited to their only class only

        System.out.println(user1.getCity());
        System.out.println(user1.getPswd());
        user1.setPswd("RadheMohan@gmail.com");
        System.out.println(user1.getPswd());

    }
}
