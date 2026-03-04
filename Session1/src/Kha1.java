import java.util.Scanner;

public class Kha1 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Nhập bán kính
        System.out.print("Nhập bán kính hình tròn: ");
        double radius = scanner.nextDouble();

        // Tính diện tích
        double area = Math.PI * radius * radius;

        // Hiển thị kết quả
        System.out.println("Diện tích hình tròn là: " + area);

        scanner.close();
    }
}
