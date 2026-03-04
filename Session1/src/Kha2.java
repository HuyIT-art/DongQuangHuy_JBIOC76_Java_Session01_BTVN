
import java.util.Scanner;

public class Kha2 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Khai báo biến
        int firstNumber;
        int secondNumber;

        // Nhập giá trị
        System.out.print("Nhập số thứ nhất: ");
        firstNumber = scanner.nextInt();

        System.out.print("Nhập số thứ hai: ");
        secondNumber = scanner.nextInt();

        // Thực hiện các phép toán
        int sum = firstNumber + secondNumber;          // Tổng
        int difference = firstNumber - secondNumber;   // Hiệu
        int product = firstNumber * secondNumber;      // Tích
        int quotient = firstNumber / secondNumber;     // Thương
        int remainder = firstNumber % secondNumber;    // Phần dư

        // In kết quả
        System.out.println("Số thứ nhất: " + firstNumber);
        System.out.println("Số thứ hai: " + secondNumber);
        System.out.println("Tổng: " + sum);
        System.out.println("Hiệu: " + difference);
        System.out.println("Tích: " + product);
        System.out.println("Thương: " + quotient);
        System.out.println("Phần dư: " + remainder);

        scanner.close();
    }
}