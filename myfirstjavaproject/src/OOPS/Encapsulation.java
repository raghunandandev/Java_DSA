package OOPS;

public class Encapsulation {
    public static void main(String args[]){
        Account ah1 = new Account();
        ah1.setAccountNo(1234432234);
        ah1.setBalance(324243.3234);
        ah1.setName("Radhe");
        ah1.setEmail("radhe@gmail.com");

        System.out.println(ah1.getAccountNo()+"\n"+ah1.getName()+"\n"+ah1.getBalance()+"\n"+ah1.getEmail()+"\n");
    }
}

class Account{
    private long accNo;
    private String name,email;
    private double balance;

    public void setAccountNo(long acNo){
        this.accNo=acNo;
    }
    public long getAccountNo(){
        return this.accNo;
    }

    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return this.name;
    }

    public void setEmail(String email){
        this.email=email;
    }
    public String getEmail(){
        return this.email;
    }

    public void setBalance(double balance){
        this.balance=balance;
    }
    public double getBalance(){
        return this.balance;
    }
}
