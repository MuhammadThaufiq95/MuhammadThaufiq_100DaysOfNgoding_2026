/*
 * Day 98: (Latihan) Fibonacci sequence from 1-N using a recursive method
 */
package pkg100daysofngoding;

import java.util.Scanner;

/**
 *
 * @author ASUS
 */
public class Day098 {
    static int fib(int pos) {
        if (pos <= 2) {
            return 1;
        }
        return fib(pos - 1) + fib(pos - 2);
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        
        if (n <= 0) {
            System.err.println("Invalid input");
            sc.close();
            return;
        }
        
        for (int i = 1; i <= n; i++) {
            System.out.print(fib(i));
            if (i < n) {
                System.out.print(" ");
            }
        }
        System.out.println();
        sc.close();
    }
}