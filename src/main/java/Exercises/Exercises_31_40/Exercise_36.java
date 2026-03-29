package Exercises.Exercises_31_40;

import java.util.Scanner;

public class Exercise_36 {
    public static void Solution() {
        System.out.println("Cách 1 - dùng while:");
        while (true) {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Nhập a: ");
            int a = scanner.nextInt();

            if (a > 0) {
                System.out.println("Đã nhập thành công");
                break;
            }
        }

        System.out.println("");

        System.out.println("Cách 2 - dùng do-while:");
        int a;
        do {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Nhập a: ");
            a = scanner.nextInt();

            if (a > 0) {
                System.out.println("Đã nhập thành công");
            }
        } while (a <= 0);

        System.out.println("");

        System.out.println("- Dùng while khi cần kiểm tra điều kiện trước khi chạy lệnh.");
        System.out.println("- Dùng do-while khi cần thực hiện lệnh trước khi kiểm tra điều kiện.");
        System.out.println("- Dùng break khi muốn thoát vòng lặp ngay lập tức.");
    }
}
