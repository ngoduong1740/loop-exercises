package Exercises.Exercises_01_10;

import java.util.Scanner;

public class Exercise_02 {
    public static void Solution() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập n: ");
        int n = scanner.nextInt();

        System.out.println("Cách 1 - Dùng % in các số lẻ:");
        for (int i = 1; i <= n; i++) {
            if (i == n) {
                System.out.println(n);
            } else if (i % 2 != 0) {
                System.out.print(i + ", ");
            }
        }

        System.out.println("Cách 2 - In các số cách nhau 2 đơn vị từ số 1:");
        for (int i = 1; i <= n; i += 2) {
            if (i == n) {
                System.out.println(i);
            } else if (i == n - 1) {
                System.out.println(i + ", " + n);
            } else {
                System.out.print(i + ", ");
            }
        }
    }
}
