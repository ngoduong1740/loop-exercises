package Exercises.Exercises_11_20;

import java.util.Scanner;

public class Exercise_19 {
    public static void Solution() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập n: ");
        int n = scanner.nextInt();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("A");
            }
            System.out.println("");
        }
    }
}
