package Exercises.Exercises_21_30;

import java.util.Scanner;

public class Exercise_21 {
    public static void Solution() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập n: ");
        int n = scanner.nextInt();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(j % 2 == 0 ? "A" : "B");
            }
            System.out.println("");
        }
    }
}
