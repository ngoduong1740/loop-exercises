package Exercises.Exercises_11_20;

import java.util.Scanner;

public class Exercise_12 {
    public static void Solution() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập n: ");
        int n = scanner.nextInt();

        boolean isPositive = true;
        int k = 1;
        while (k <= n) {
            System.out.print(isPositive ? k : -k);

            k = 2 * k + 1;
            isPositive = !isPositive;

            if (k <= n) {
                System.out.print(", ");
            }
        }
        System.out.println("");
    }
}
