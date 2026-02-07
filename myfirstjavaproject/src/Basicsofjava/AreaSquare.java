package Basicsofjava;

import java.util.*;

public class AreaSquare {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        float side = sc.nextFloat();
        float ar = side * side;
        System.out.print("Area of Square : "+ar);

        sc.close();
    }
}
