package Exercises.Exercises_31_40;

import java.util.Scanner;

public class Exercise_31 {
    public static void Solution() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập n: ");
        int n = scanner.nextInt();

        int i = 1;
        do {
            int j = 1;
            do {
                System.out.println(i + " - " + j);
                j++;
            } while (j <= n);
            i++;
        } while (i <= n);
    }
}
