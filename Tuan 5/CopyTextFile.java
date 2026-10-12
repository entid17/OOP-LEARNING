import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class CopyTextFile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập đường dẫn tệp nguồn: ");
        String sourcePath = scanner.nextLine();

        System.out.print("Nhập đường dẫn tệp đích: ");
        String destPath = scanner.nextLine();

        BufferedReader reader = null;
        PrintWriter writer = null;
        int lineCount = 0;
        boolean success = false;

        try {
            try {
                reader = new BufferedReader(new FileReader(sourcePath));
            } catch (FileNotFoundException e) {
                System.err.println("Source file not found.");
                return;
            }

            try {
                writer = new PrintWriter(new FileWriter(destPath));
            } catch (FileNotFoundException e) {
                System.err.println("Cannot create destination file.");
                return;
            }

            String line;
            while ((line = reader.readLine()) != null) {
                writer.println(line);
                lineCount++;
            }

            success = true;

        } catch (IOException e) {
            System.err.println("I/O error.");
            e.printStackTrace();
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    System.err.println("I/O error.");
                    e.printStackTrace();
                }
            }
            if (writer != null) {
                writer.close();
            }
            scanner.close();
        }

        if (success) {
            System.out.println("Sao chép thành công. Tổng số dòng đã sao chép: " + lineCount);
        }
    }
}