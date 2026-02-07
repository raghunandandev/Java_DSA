package Pattern;

public class HollowInvertedTri {
    public static void main(String[] args) {
        int i,j;
        for(i=0;i<=4;i++){
            for(j=0;j<=4-i;j++){
                if(i==0 || j==0 || (i+j)==4){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}