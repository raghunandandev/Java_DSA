package YouTube;

public class SwastikYT {

     /*   1 2 3 4 5 6 7
     * 1  *     * * * *
     * 2  *     *
     * 3  *     *
     * 4  * * * * * * *
     * 5        *     *
     * 6        *     *
     * 7  * * * *     *
     */

     public static void main(String[] args) {
          for(int i=1;i<=7;i++){
               for(int j=1;j<=7;j++){
                    if((i==4 || j==4) || (j==1 && i<4) || (j==7 && i>4) || ( i==1 && j>4) || (i==7 && j<4)){
                         System.out.print("* ");
                    }else{
                         System.out.print("  ");
                    }
               }
               System.out.println();
          }
     }
     



}
