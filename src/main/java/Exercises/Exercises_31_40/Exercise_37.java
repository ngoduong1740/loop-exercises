package Exercises.Exercises_31_40;

import java.util.Scanner;

public class Exercise_37 {
    public static void Solution() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập n: ");
        int n = scanner.nextInt();

        System.out.println("Cách 1 - Dùng % để tìm số âm (chia hết cho 6):");
        for (int i = 2; i <= n; i += 2) {
            int number = i % 6 == 0 ? -i : i;
            if (i == n) {
                System.out.println(number);
            } else if (i == n - 1) {
                System.out.println(number + ", " + n);
            } else {
                System.out.print(number + ", ");
            }
        }

        System.out.println("");

        System.out.println("Cách 2 - Dùng một biến tìm số âm (cách mỗi 2 số dương):");
        int count = 0;
        for (int i = 2; i <= n; i += 2) {
            count++;
            int number;

            if (count == 3) {
                number = -i;
                count = 0;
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
