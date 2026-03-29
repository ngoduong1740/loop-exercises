package Exercises.Exercises_01_10;

import java.util.Scanner;

public class Exercise_03 {
    public static void Solution() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập n: ");
        int n = scanner.nextInt();

        for (int i = 2; i <= 2 * n; i += 2) {
            if (i == 2 * n) {
                System.out.println(i);
            } else {
                System.out.print(i + ", ");
            }
        }
    }
}
