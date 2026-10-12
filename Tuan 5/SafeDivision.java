import java.util.InputMismatchException;
import java.util.Scanner;

public class SafeDivision {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Nhập số nguyên a: ");
            int a = sc.nextInt();

            System.out.print("Nhập số nguyên b: ");
            int b = sc.nextInt();

            int result = a / b;
            System.out.println("Kết quả phép chia: " + result);

        } catch (InputMismatchException e) {
            System.err.println("Lỗi: Dữ liệu nhập vào không phải là số nguyên!");
        } catch (ArithmeticException e) {
            System.err.println("Lỗi: Không thể thực hiện phép chia cho 0!");
        } finally {
            System.out.println("Program finished.");
            sc.close();
        }
    }
}