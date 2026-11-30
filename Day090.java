/*
 * Day 90: Method's Parameter
 */
package pkg100daysofngoding;

import java.util.Scanner;

/**
 *
 * @author ASUS
 */
public class Day090 {
    static String bio(String name, int age) {
        return "Interesting, so your name is "+name+" and you're "+age+" years old";
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Age : ");
        int age = sc.nextInt();
        
        System.out.println(bio(name, age));
        sc.close();
    }
}