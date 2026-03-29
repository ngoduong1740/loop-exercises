package Exercises.Exercises_31_40;

import java.util.Scanner;

public class Exercise_38 {
    public static void Solution() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập n: ");
        int n = scanner.nextInt();

        int lastNegativeNumber = 0;
        int k = 4;
        for (int i = 2; i <= n; i += 2) {
            int number;
            if (i == lastNegativeNumber + k) {
                number = -i;
                lastNegativeNumber = i;
                k += 2;
            } else {
                number = i;
            }

            if (i == n) {
                System.out.println(number);
            } else if (i == n - 1) {
                System.out.println(number + ", " + n);
            } else {
                System.out.print(number + ", ");
            }
        }
    }
}
