package Exercises.Exercises_01_10;

import java.util.Scanner;

public class Exercise_06 {
    public static void Solution() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập n: ");
        int n = scanner.nextInt();

        System.out.println("Cách 1 - Dùng %:");
        for (int i = 2; i <= n; i += 2) {
            int number = i % 4 == 0 ? -i : i;
            if (i == n) {
                System.out.println(number);
            } else if (i == n - 1) {
                System.out.println(number + ", " + n);
            } else {
                System.out.print(number + ", ");
            }
        }

        System.out.println("");

        System.out.println("Cách 2 - Dùng biến:");
        boolean isPositive = true;
        for (int i = 2; i <= n; i += 2) {
            int number = isPositive ? i : -i;
            if (i == n) {
                System.out.println(number);
            } else if (i == n - 1) {
                System.out.println(number + ", " + n);
            } else {
                System.out.print(number + ", ");
            }
            isPositive = !isPositive;
        }
    }
}
