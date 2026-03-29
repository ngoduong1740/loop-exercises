package Exercises.Exercises_11_20;

import java.util.Scanner;

public class Exercise_14 {
    public static void Solution() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập a: ");
        int a = scanner.nextInt();
        System.out.print("Nhập b: ");
        int b = scanner.nextInt();

        int temp1, temp2;
        if (a > b) {
            temp1 = a;
            temp2 = b;
        } else {
            temp1 = b;
            temp2 = a;
        }

        while (temp2 != 0) {
            int temp = temp2;
            temp2 = temp1 % temp2;
            temp1 = temp;
        }
        System.out.println("UCLN = " + temp1);
        System.out.println("BCNN = " + (a * b / temp1));
    }
}
