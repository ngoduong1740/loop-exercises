package Exercises.Exercises_21_30;

import java.util.Scanner;

public class Exercise_29 {
    public static void Solution() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập n: ");
        int n = scanner.nextInt();

        int i = 1;
        do {
            if (i == n) {
                System.out.println(i);
            } else if (i + 2 > n) {
                System.out.println(i + ", " + n);
            } else {
                System.out.print(i + ", ");
            }
            i += 2;
        } while (i <= n);
    }
}
