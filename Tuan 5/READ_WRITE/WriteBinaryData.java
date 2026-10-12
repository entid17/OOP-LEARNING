package READ_WRITE;

import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class WriteBinaryData {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập tên tệp cần ghi (ví dụ: numbers.dat): ");
        String fileName = scanner.nextLine();

        System.out.print("Nhập số lượng phần tử n: ");
        int n = scanner.nextInt();

        DataOutputStream dos = null;
        try {
            dos = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(fileName)));

            System.out.println("Nhập " + n + " số nguyên:");
            for (int i = 0; i < n; i++) {
                int value = scanner.nextInt();
                dos.writeInt(value);
            }

            dos.flush();
            System.out.println("Ghi dữ liệu thành công vào tệp " + fileName);

        } catch (IOException e) {
            System.err.println("Lỗi khi ghi tệp: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (dos != null) {
                try {
                    dos.close();
                } catch (IOException e) {
                    System.err.println("Lỗi khi đóng luồng: " + e.getMessage());
                }
            }
            scanner.close();
        }
    }
}