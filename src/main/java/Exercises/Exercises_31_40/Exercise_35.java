package Exercises.Exercises_31_40;

import java.util.Scanner;

public class Exercise_35 {
    public static void Solution() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập n: ");
        int n = scanner.nextInt();

        int output = 0;
        int k = 0;
        while (n != 0) {
            output += (n % 2) * Math.pow(10, k);
            n /= 2;
            k++;
        }

        System.out.println("Nhị phân của " + n + " là: " + output);
    }
}
