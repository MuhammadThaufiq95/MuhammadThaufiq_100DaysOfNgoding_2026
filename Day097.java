/*
 * Day 97: Recursive Method
 */
package pkg100daysofngoding;

import java.util.Scanner;

/**
 *
 * @author ASUS
 */
public class Day097 {
    static void countdown(int n) {
        if (n <= 0) {
            System.out.println("START!");
            return;
        }
        System.out.println(n);
        countdown(n - 1);
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Starting number: ");
        int n = sc.nextInt();
        
        System.out.println("\nCountdown: ");
        countdown(n);
        
        sc.close();
    }
}