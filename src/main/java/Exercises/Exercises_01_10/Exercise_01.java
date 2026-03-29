package Exercises.Exercises_01_10;

import java.util.Scanner;

public class Exercise_01 {
    public static void Solution() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập n: ");
        int n = scanner.nextInt();

        for (int i = 1; i <= n; i++) {
            if (i == n) {
                System.out.println(i);
            } else {
                System.out.print(i + ", ");
            }
        }
    }
}
