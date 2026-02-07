package OOPS.Inheritance;

public class BoxWeight extends Box{
    int wt;

   public BoxWeight(int ht,int wd,int ln,int wt,int wgt){
        
        super(ht,wd,ln,wt);//constructor calling to the parent class constructor must be the first statement
        //in the constructor declaration of base class
        //here super will invoke the base class constructor in order to initialise the attributes of 
        //base class

        // since we have the wt variable in both the parent and child class 
        // in order the use the wt variable of base class in child class 
        // we will use super keyword to access that 
        //this.wt=super.wt;
        //super(ht,wd,ln); 

        this.wt=wgt;
   }

    public BoxWeight(int ht, int wd, int ln, int wt) {
        super(ht, wd, ln);
        super.wt = wt;
    }

    public BoxWeight(BoxWeight obj){
        super(obj);
        this.wt=obj.wt;
    }

   

    
}
