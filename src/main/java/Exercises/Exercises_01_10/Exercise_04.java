package Exercises.Exercises_01_10;

import java.util.Scanner;

public class Exercise_04 {
    public static void Solution() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập n: ");
        int n = scanner.nextInt();

        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }

        System.out.println("Tổng từ 1 tới " + n + " là: " + sum);
    }
}
