import java.util.Scanner;

public class Gioi1 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Nhập phân số thứ nhất
        System.out.print("Nhập tử số phân số thứ nhất: ");
        int a = scanner.nextInt();

        System.out.print("Nhập mẫu số phân số thứ nhất: ");
        int b = scanner.nextInt();

        // Nhập phân số thứ hai
        System.out.print("Nhập tử số phân số thứ hai: ");
        int c = scanner.nextInt();

        System.out.print("Nhập mẫu số phân số thứ hai: ");
        int d = scanner.nextInt();

        // Tính tổng
        int numerator = a * d + b * c;   // ad + bc
        int denominator = b * d;         // bd

        // In kết quả
        System.out.println("Tổng hai phân số là: "
                + numerator + "/" + denominator);

        scanner.close();
    }
}
