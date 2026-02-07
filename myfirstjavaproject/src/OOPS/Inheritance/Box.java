package OOPS.Inheritance;

public class Box {
    int ht;
    int wd;
    int ln;
    int wt;
    public Box(int ht, int wd, int ln,int wt) {
        this.ht = ht;
        this.wd = wd;
        this.ln = ln;
        this.wt = wt;
    }
    public Box(int ht, int wd, int ln) {
        this.ht = ht;
        this.wd = wd;
        this.ln = ln;
    }

    public Box(Box bObj){
        this.ht = bObj.ht;
        this.wd = bObj.wd;
        this.ln = bObj.ln;
        this.wt = bObj.wt;
    }

    

    
}
