import Exercises.Exercises_01_10.Exercises_01_10;
import Exercises.Exercises_11_20.Exercises_11_20;
import Exercises.Exercises_21_30.Exercises_21_30;
import Exercises.Exercises_31_40.Exercises_31_40;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("Chọn bài tập 1-40 (nhập 0 để thoát): ");
            int number = scanner.nextInt();

            if (number == 0) {
                System.out.println("Thoát!");
                break;
            }

            if (number < 1 || number > 40) {
                System.out.println("Vui lòng nhập số trong khoảng 1-40!");
                continue;
            }

            if (number < 11) {
                Exercises_01_10.getExercise(number);
            } else if (number < 21) {
                Exercises_11_20.getExercise(number);
            } else if (number < 31) {
                Exercises_21_30.getExercise(number);
            } else {
                Exercises_31_40.getExercise(number);
            }
        }
    }
}
