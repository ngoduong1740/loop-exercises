package Exercises.Exercises_11_20;

public class Exercise_16 {
    public static void Solution() {
        System.out.println("Đoạn 1:");
        for (int i = 1; i <= 10; i++)
            for (int j = 2; j <= 20; j++)
                System.out.println("i=" + i + " j=" + j);

        System.out.println("Đoạn 2:");
        for (int i = 1; i <= 10; i++) {
            for (int j = 20; j >= 1; j--)
                System.out.println("i=" + i + " j=" + j);
        }

        System.out.println("Đoạn 3:");
        for (int i = 1; i <= 10; i++) {
            for (int j = 2; j <= 20; j = j + 2) {
                System.out.println("i=" + i + " j=" + j);
            }
        }

        System.out.println("Đoạn 4:");
        for (int i = 1; i <= 10; i++)
            for (int j = 2; j <= 20; j = j + 2)
                for (int k = 3; k <= 30; k = k + 3)
            System.out.println("i=" + i + " j=" + j + " k=" + k);

        System.out.println("1. Trong các vòng for lồng nhau thì sau khi vòng for trong cùng");
        System.out.println("chạy xong thì vòng for trước nó mới chạy bước tiếp theo.");
        System.out.println("2. Dùng { sau mỗi câu lệnh for khiến cho việc xác định phạm vi");
        System.out.println("vòng for rõ ràng hơn.");
    }
}
