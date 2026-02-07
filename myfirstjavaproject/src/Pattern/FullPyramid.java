package Pattern;

public class FullPyramid {
    public static void main(String args[]){
        int i,j,k;
        for(i=0;i<=4;i++){
            for(j=4;j>=i;j--){
                if(j>i){
                    System.out.print(" ");
                }
                else{
                    for(k=0;k<=j*2;k++){
                        if(k%2==0) System.out.print("*");
                        else System.out.print(" ");
                    }
                }
            }
            System.out.println();
        }
        
    }
}
