/*
 * Day 99: (Latihan) Sequence of Prime Numbers from 1-N
 */
package pkg100daysofngoding;

import java.util.Scanner;

/**
 *
 * @author ASUS
 */
public class Day099 {
    static boolean prime(int num) {
        if (num < 2) {
            return false;
        }
        
        for (int i = 2; i < num; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        
        boolean first = true;
        for (int i = 2; i <= n; i++) {
            if (prime(i)) {
                if (!first) {
                    System.out.print(" ");
                }
                System.out.print(i);
                first = false;
            }
        }
        System.out.println();
        sc.close();
    }
}