package Basicsofjava;

public class PrimeRange {
    public static void Prime(int sv,int ev){
        int j,i;
        for(i=sv;i<=ev;i++){
            for(j=2;j<i;j++){
                if(i%j==0){
                    break;
                }
            }
            if(i==j){
                System.out.print(i+" ");
            }
        }
    }
    public static void main(String args[]){
        Prime(1,31);
    }
}
