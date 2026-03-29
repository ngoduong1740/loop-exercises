package Exercises.Exercises_21_30;

import java.util.Scanner;

public class Exercise_27 {
    public static void Solution() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập n: ");
        int n = scanner.nextInt();

        int i = 0;
        while (i < n) {
            int j = 0;
            while (j < n + i) {
                if (j < n - 1 - i) {
                    System.out.print(" ");
                } else {
                    System.out.print("*");
                }
                j++;
            }
            System.out.println("");
            i++;
        }
    }
}
