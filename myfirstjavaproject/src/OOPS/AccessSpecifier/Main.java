package OOPS.AccessSpecifier;

import OOPS2.*;

public class Main extends Protected2 {
     public static void main(String[] args) {
        Main obj = new Main();

        obj.data();
        // System.out.println(obj.name); in this case I can't access name attribute of protected2
        // as it is declared as default variable
        
        // Protected2 obj2 = new Main();
        // obj2.data();
        // you can access only with the reference variable of subclass only

        
    }
}
