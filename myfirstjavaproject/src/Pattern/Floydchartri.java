package Pattern;

public class Floydchartri {
    public static void main(String args[]){
        int i,k=0;
        for(i=0;i<=5;i++){
            for(int j=0;j<=i;j++){
                System.out.printf("%c",(65+k));
                k++;
            }
            System.out.println();
        }
    }
    
}
