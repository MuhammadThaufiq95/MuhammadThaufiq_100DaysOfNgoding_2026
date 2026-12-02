/*
 * Day 92: ceil(), floor(), and round() method
 */
package pkg100daysofngoding;

import java.util.Scanner;

/**
 *
 * @author ASUS
 */
public class Day092 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        double n = sc.nextDouble();
        
        System.out.println(Math.ceil(n));
        System.out.println(Math.floor(n));
        System.out.println(Math.round(n));
        sc.close();
    }
}