/*
 * Day 95: (Latihan) Performing Addition, Subtraction, Multiplication, and Division Using Non-Void Methods
 */
package pkg100daysofngoding;

import java.util.Scanner;

/**
 *
 * @author ASUS
 */
public class Day095 {
    static int addition (int a, int b) {
        return a + b;
    }
    
    static int subtraction (int a, int b) {
        return a - b;
    }
    
    static int multiplication (int a, int b) {
        return a * b;
    }
    
    static double division (int a, int b) {
        return (double) a / b;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int a = sc.nextInt();
        int b = sc.nextInt();
        
        System.out.println();
        System.out.print("Choose operator (+, -, *, /): ");
        char opr = sc.next().charAt(0);
        
        switch (opr) {
            case '+':
                System.out.println(addition(a, b));
                break;
            case '-':
                System.out.println(subtraction(a, b));
                break;
            case '*':
                System.out.println(multiplication(a, b));
                break;
            case '/':
                if (b == 0) {
                    System.err.println("Cannot divide by 0!");
                } else {
                    System.out.println(division(a, b));
                }
                break;
            default:
                System.err.println("invalid input");
        }
        sc.close();
    }
}