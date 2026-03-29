package Exercises.Exercises_11_20;

import java.util.Scanner;

public class Exercise_13 {
    public static void Solution() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập m: ");
        int m = scanner.nextInt();

        int sum = 0;
        int product = 1;
        while (m > 0) {
            int n = m % 10;
            sum += n;
            product *= n;
            m /= 10;
        }

        System.out.println("Tổng và tích các chữ số của m là:");
        System.out.println("S = " + sum);
        System.out.println("P = " + product);
    }
}
