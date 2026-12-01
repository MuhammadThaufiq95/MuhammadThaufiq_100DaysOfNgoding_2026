/*
 * Day 91: Keyword return
 */
package pkg100daysofngoding;

import java.util.Scanner;

/**
 *
 * @author ASUS
 */
public class Day091 {
    static String text (int age) {
        if (age > 100) {
            return "You're too damn old!";
        } else if (age > 18) {
            return "You're an adult";
        }
        return "You're still a child";
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        
        String out = text(age);
        System.out.println(out);
    }
}