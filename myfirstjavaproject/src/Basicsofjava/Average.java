package Basicsofjava;

import java.util.*;

public class Average {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        float n1 = sc.nextFloat();
        float n2 = sc.nextFloat();
        float n3 = sc.nextFloat();
        float avg = (n1 + n2 + n3) / 3;
        System.out.println("Average of three numners is : "+avg);
        sc.close();
    }
}
