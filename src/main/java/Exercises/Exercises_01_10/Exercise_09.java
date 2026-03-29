package Exercises.Exercises_01_10;

import java.util.Scanner;

public class Exercise_09 {
    public static void Solution() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập n: ");
        int n = scanner.nextInt();

        System.out.println("Cách 1 - Dùng % để in các số lẻ");
        int i = 1;
        while (i <= n) {
            if (i == n) {
                System.out.println(i);
            }

            if (i % 2 != 0) {
                System.out.print(i + ", ");
            }
            i++;
        }

        System.out.println("Cách 2 - In các số cách nhau 2 đơn vị từ số 1");
        i = 1;
        while (i <= n) {
            if (i == n) {
                System.out.println(i);
            } else if (i + 1 == n) {
                System.out.println(i + ", " + (i + 1));
            } else {
                System.out.print(i + ", ");
            }
            i += 2;
        }
    }
}
