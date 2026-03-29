package Exercises.Exercises_01_10;

import java.util.Scanner;

public class Exercise_05 {
    public static void Solution() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập n: ");
        int n = scanner.nextInt();

        double sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += 1.0 / i;
        }
        System.out.println("Kết quả: S = " + sum);
    }
}
