package READ_WRITE;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class ReadBinaryData {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập tên tệp cần đọc (ví dụ: numbers.dat): ");
        String fileName = scanner.nextLine();

        DataInputStream dis = null;
        try {
            dis = new DataInputStream(new BufferedInputStream(new FileInputStream(fileName)));

            System.out.println("Các số nguyên đọc được từ tệp:");
            while (true) {
                int number = dis.readInt();
                System.out.print(number + " ");
            }

        } catch (EOFException e) {
            System.out.println("\nĐã đọc hết dữ liệu từ tệp (Gặp EOF).");
        } catch (FileNotFoundException e) {
            System.err.println("Lỗi: Không tìm thấy tệp " + fileName);
        } catch (IOException e) {
            System.err.println("Lỗi I/O khi đọc tệp: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (dis != null) {
                try {
                    dis.close();
                } catch (IOException e) {
                    System.err.println("Lỗi khi đóng luồng: " + e.getMessage());
                }
            }
            scanner.close();
        }
    }
}
