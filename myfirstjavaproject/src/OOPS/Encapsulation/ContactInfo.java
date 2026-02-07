package OOPS.Encapsulation;

public class ContactInfo {
    int regId;
    String name;
    String city;
    private String pswd;
    private String email;
    
    public ContactInfo(int regId,String name,String city,String pswd,String email){
        this.regId=regId;
        this.name=name;
        this.city=city;
        this.pswd=pswd;
        this.email=email;
        System.out.println("Constructor Called !!!!!!!!!");
    }

    public int getRegId() {
        return regId;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public String getPswd() {
        return pswd;
    }

    public String getEmail() {
        return email;
    }

    public void setRegId(int regId){
        this.regId=regId;
    }
    public void setName(String name){
        this.name=name;
    }
    public void setCity(String city){
        this.city=city;
    }
    public void setPswd(String pswd){
        this.pswd=pswd;
    }
    public void setEmail(String email){
        this.email=email;
    }


    
}
