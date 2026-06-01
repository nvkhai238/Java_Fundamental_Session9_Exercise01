package presentation;

import module.Rectangle;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double w = 0, h = 0;

        System.out.println("=== CHƯƠNG TRÌNH XỬ LÝ HÌNH CHỮ NHẬT ===");

        while (true) {
            System.out.print("Nhập chiều rộng: ");
            if (sc.hasNextDouble()) {
                w = sc.nextDouble();
                if (w > 0) break;
            }
            sc.nextLine();
            System.out.println("Kích thước phải là số dương lớn hơn 0. Vui lòng nhập lại!");
        }

        while (true) {
            System.out.print("Nhập chiều cao: ");
            if (sc.hasNextDouble()) {
                h = sc.nextDouble();
                if (h > 0) break;
            }
            sc.nextLine();
            System.out.println("Kích thước phải là số dương lớn hơn 0. Vui lòng nhập lại!");
        }

        System.out.println("\n--- KẾT QUẢ ---");
        Rectangle rect = new Rectangle(w, h);
        rect.printInfo();

        sc.close();
    }
}
