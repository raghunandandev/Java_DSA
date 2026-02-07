package OOPS.Inheritance;

public class BoxPrice extends BoxWeight{

    int price;

    public BoxPrice(int ht, int wd, int ln, int wt, int wgt, int price) {
        super(ht, wd, ln, wt, wgt);
        this.price = price;
    }

}
