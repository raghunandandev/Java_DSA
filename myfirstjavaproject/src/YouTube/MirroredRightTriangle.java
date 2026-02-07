package YouTube;

public class MirroredRightTriangle {
   /*
    * *          n = 5 ;
    * * *
    * * * *
    * * * * *
    * * * * * *
    */

    public static void printStar(int st){
      if(st == 0){
         return;
      }
      System.out.print("* ");
      printStar(st-1);
    }

    public static void printSpace(int sp){
      if(sp == 0){
         return;
      }
      System.out.print("  ");
      printSpace(sp-1);
    }

   public static void printPattern(int n,int nol,int st,int sp){
      if(nol > n){
         return;
      }
      printStar(st);
      printSpace(sp);
      printSpace(sp);
      printStar(st);
      //printStar(st);
      // printSpace(sp);
      System.out.println();
      printPattern(n, nol+1, st+1, sp-1);
   }
   public static void printPattern2(int n,int nol,int st,int sp){
      if(nol > n){
         return;
      }
      printStar(st);
      printSpace(sp);
      printSpace(sp);
      printStar(st);
      //printStar(st);
      // printSpace(sp);
      System.out.println();
      printPattern2(n, nol+1, st-1, sp+1);
   }

   public static void main(String[] args) {
      int n = 5;
      int st = 1;
      int sp = n - 1;
      int nol = 1;
      printPattern(n, nol, st, sp);
      printPattern2(n, nol, 5, 0);

   }
}
