package Exercises.Exercises_11_20;

import java.util.Scanner;

public class Exercise_18 {
    public static void Solution() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập n: ");
        int n = scanner.nextInt();

        double sum = 0;
        for (int i = 1; i <= 2 * n - 1; i += 2) {
            int k = 1;
            for (int j = 1; j <= i; j++) {
                k *= j;
            }
            sum += 1.0 / k;
        }
        System.out.println("S = " + sum);
    }
}
