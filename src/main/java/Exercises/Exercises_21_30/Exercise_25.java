package Exercises.Exercises_21_30;

import java.util.Scanner;

public class Exercise_25 {
    public static void Solution() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập n: ");
        int n = scanner.nextInt();

        int i = 1;
        while (i <= n) {
            int j = 1;
            while (j <= n) {
                System.out.println(i + " - " + j);
                j++;
            }
            i++;
        }
    }
}
