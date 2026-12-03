/*
 * Day 93: (Latihan) Printing using a void method
 */
package pkg100daysofngoding;

import java.util.Scanner;

/**
 *
 * @author ASUS
 */
public class Day093 {
    static void printer (String name, String hobby) {
        System.out.println("Name : "+name);
        System.out.println("Hobby: "+hobby);
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Your name : ");
        String name = sc.nextLine();
        System.out.print("Your hobby: ");
        String hobby = sc.nextLine();
        
        printer(name, hobby);
        sc.close();
    }
}
