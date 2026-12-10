package pkg100daysofngoding;

import java.util.*;

public class Day100 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        
        boolean first = true;
        
        if (n <= 0) {
            System.err.println("Invalid input");
            sc.close();
            return;
        } else {
            System.out.print("Genap : ");
            for (int i = 1; i <= n; i++) {
                if (i % 2 == 0) {
                    if (!first) {
                        System.out.print(" ");
                    }
                    System.out.print(i);
                    first = false;
                }
            }
            System.out.println();
            System.out.print("Ganjil: ");
            first = true;
            for (int i = 1; i <= n; i++) {
                if (i % 2 != 0) {
                    if (!first) {
                        System.out.print(" ");
                    }
                    System.out.print(i);
                    first = false;
                }
            }
            System.out.println();
        }
        sc.close();
    }
}
