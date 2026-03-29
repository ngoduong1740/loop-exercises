package Exercises.Exercises_21_30;

import java.util.Scanner;

public class Exercise_30 {
    public static void Solution() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập n: ");
        int n = scanner.nextInt();

        int a = 0;
        int b = 1;
        do {
            int temp = a + b;
            if (temp == n) {
                System.out.println(temp);
            } else {
                System.out.print(temp + ", ");
            }
            a = b;
            b = temp;
        } while (a + b <= n);

        if (b < n) {
            System.out.println(n);
        }
    }
}
