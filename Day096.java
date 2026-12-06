/*
 * Day 96: (Latihan) Calculating the area of ​​a square using a non-void method based on its parameters
 */
package pkg100daysofngoding;

import java.util.Scanner;

/**
 *
 * @author ASUS
 */
public class Day096 {
    static int square(int n) {
        return n * n;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        
        System.out.println(square(n));
        
        sc.close();
    }
}