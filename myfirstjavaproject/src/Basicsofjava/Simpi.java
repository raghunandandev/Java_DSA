package Basicsofjava;

public class Simpi {
    public static void simpiDidi(String didi , String wish , String bhai , int rel){
        if(rel == 10000){
            return;
        }
        System.out.println(didi);
        System.out.println(wish);
        System.out.println(bhai);

        simpiDidi(didi, wish, bhai , rel++);
    }
    public static void main(String args[]){
        String didi = "Simpi Didi :-)";
        String wish = "Aap hamesha khush rhna :-)";
        String bhai = "with love aapka chhota bhai deva ;-) ";

        simpiDidi(didi, wish, bhai ,0);
    }
}
