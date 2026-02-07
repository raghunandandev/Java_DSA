package Basicsofjava;

import java.util.*;

public class FiboAndFact {
    public static int fibo(int n) {
        if (n == 1 || n == 2) {
            return 1;
        }
        return fibo(n - 1) + fibo(n - 2);
    }

    public static int factorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int num;
        System.out.print("Enter the nth term :");
        num = sc.nextInt();
        System.out.println("nth term of series is " + fibo(num));
        System.out.print("Enter a number to find factorial :");
        num = sc.nextInt();
        System.out.println("Factorial of " + num + "is " + factorial(num));
        sc.close();
    }
}
