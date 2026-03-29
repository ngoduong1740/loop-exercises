package Exercises.Exercises_01_10;

import java.util.Scanner;

public class Exercise_10 {
    public static void Solution() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập n: ");
        int n = scanner.nextInt();

        int a = 0;
        int b = 1;
        while (a + b < n) {
            System.out.print(a + b + ", ");
            int temp = a + b;
            a = b;
            b = temp;
        }
        System.out.println(n);
    }
}
