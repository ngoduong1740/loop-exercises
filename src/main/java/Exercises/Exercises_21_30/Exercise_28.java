package Exercises.Exercises_21_30;

import java.util.Scanner;

public class Exercise_28 {
    public static void Solution() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập n: ");
        int n = scanner.nextInt();

        int i = 1;
        do {
            if (i == n) {
                System.out.println(i);
            } else {
                System.out.print(i + ", ");
            }
            i++;
        } while (i <= n);
    }
}
