package pkg100daysofngoding;

import java.util.*;

public class Day100 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        
        if (n <= 0) {
            System.err.println("Invalid input");
            sc.close();
            return;
        } else {
            System.out.print("Genap : ");
            for (int i = 1; i <= n; i++) {
                if (i % 2 == 0) {
                    System.out.print(i);
                    if (i < n) {
                        System.out.print(" ");
                    }
                }
            }
            System.out.println();
            System.out.print("Ganjil: ");
            for (int i = 1; i <= n; i++) {
                if (i % 2 != 0) {
                    System.out.print(i);
                    if (i < n) {
                        System.out.print(" ");
                    }
                }
            }
            System.out.println();
            sc.close();
        }
    }
}