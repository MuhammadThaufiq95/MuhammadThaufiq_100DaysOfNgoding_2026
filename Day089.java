/*
 * Day 89: Non-Void method
 */
package pkg100daysofngoding;

import java.util.Scanner;

/**
 *
 * @author ASUS
 */
public class Day089 {
    static String format (String name) {
        return "Interesting, so your name is "+name+" then?";
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Name: ");
        String print = sc.nextLine();
        
        String result = format(print);
        System.out.println(result);
        
        sc.close();
    }
}