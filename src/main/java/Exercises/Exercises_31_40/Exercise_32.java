package Exercises.Exercises_31_40;

import java.util.Scanner;

public class Exercise_32 {
    public static void Solution() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập n: ");
        int n = scanner.nextInt();

        int i = 0;
        do {
            int j = 0;
            do {
                System.out.print("*");
                j++;
            } while(j <= i);
            System.out.println("");
            i++;
        } while (i < n);
    }
}
