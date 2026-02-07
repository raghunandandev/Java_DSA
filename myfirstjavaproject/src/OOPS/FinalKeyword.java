package OOPS;

public class FinalKeyword {
    public static void main(String[] args) {
        // final int id = 1223;
        // // trying to change the value assigned to the variable which has been declared as final

        // //id = 2323;//uncommenting this line will throw an error
        // System.out.println(id);

        // final String pswd;
        // System.out.println("Trying to initialise this after declaring the final variable");
        // pswd = "Hello@Raghunandan";
        // System.out.println(pswd);
        // //pswd="abc@345";
        
        // //Final keyword in referencing objects
        
        // FinalDemo obj = new FinalDemo();
        // //obj.nos=34;//nos is a final field hence it can't be reinitialised 
        // System.out.println(obj.nos);

        // final FinalDemo obj2 = new FinalDemo();
        // System.out.println(obj2.nos);
        // obj2.nos=43;//
        // System.out.println(obj2.nos);
        // //in this case it working totally fine because when we declare object as final then in that case
        // // we make the reference as final but value stored at that reference can be changed 

        // FinalDemo obj = new FinalDemo();
        // System.out.println(FinalDemo.NOS);
        // //FinalDemo.nos=43;//cannot be reassigned

        // subFinal subObj = new subFinal();
        // subObj.displayInfo();
        // subObj.crucialInfo();

    }   
}

final class FinalDemo{
    // static final int NOS=54;
    // //static final int nos = 32;
    // //if we declare a field variable as static and final at the same time then it is called as constant 

    // // //Second type of initialisation is that the in static block
    // // static{
    // //     nos=89;
    // // }

    // // //Constructor initialisation is not possible for a field which is static final
    // // FinalDemo(){
    // //     nos=12;
    // // }

    // public void displayInfo(){
    //     System.out.println("This method displays information of the user");

    // }

    // public final void crucialInfo(){
    //     System.out.println("This method contaiins crucial data of user");
    // }
}
// class subFinal extends FinalDemo{  //we cannot inherit FinalDemo class here as it is declared final
//     //overriding the displayInfo() method
//     public void displayInfo(){
//         System.out.println("Data Overridden");
//     }

//     // //trying to override the final method crucialInfo()
//     // public void crucialInfo(){
//     //     System.out.println("Data cannot be override for this method since it is final ");
//     // }
// }