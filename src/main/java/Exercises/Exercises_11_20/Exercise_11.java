package Exercises.Exercises_11_20;

import java.util.Scanner;

public class Exercise_11 {
    public static void Solution() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập n: ");
        int n = scanner.nextInt();

        int k = 0;
        while (2 * k + 1 < n) {
            System.out.print(2 * k + 1 + ", ");
            k = 2 * k + 1;
        }
        System.out.println(n);
    }
}
