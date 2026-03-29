package Exercises.Exercises_31_40;

import java.util.Scanner;

public class Exercise_33 {
    public static void Solution() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập n: ");
        int n = scanner.nextInt();

        int i = 0;
        do {
            int j = 0;
            do {
                if (j < n - 1 - i) {
                    System.out.print(" ");
                } else {
                    System.out.print("*");
                }
                j++;
            } while (j < n + i);
            System.out.println("");
            i++;
        } while (i < n);
    }
}
