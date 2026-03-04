import java.util.Scanner;

public class Gioi2 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Khai báo biến
        float width, height;
        float area, perimeter;

        // Nhập dữ liệu
        System.out.print("Nhập chiều rộng: ");
        width = scanner.nextFloat();

        System.out.print("Nhập chiều cao: ");
        height = scanner.nextFloat();

        // Tính diện tích và chu vi
        area = width * height;
        perimeter = 2 * (width + height);

        // In kết quả
        System.out.println("Diện tích hình chữ nhật là: " + area);
        System.out.println("Chu vi hình chữ nhật là: " + perimeter);

        scanner.close();
    }
}