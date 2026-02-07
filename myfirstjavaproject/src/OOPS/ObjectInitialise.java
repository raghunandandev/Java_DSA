package OOPS;

public class ObjectInitialise {
    static String swName;
    static int version;

    static void set(String sNm,int v){
        swName = sNm;
        version=v;
    }

    static void get(){
        System.out.println(swName);
        System.out.println(version);
    }

    public static void main(String args[]){
        ObjectInitialise.set("vsCode",10);
        ObjectInitialise.get();
    }
}
