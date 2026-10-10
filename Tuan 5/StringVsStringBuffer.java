public class StringVsStringBuffer {
    public static void useString() {
        long startTime = System.currentTimeMillis();

        String str = "";
        for (int i = 0; i < 100_000; i++) {
            str += "Hello";
        }

        long endTime = System.currentTimeMillis();
        System.out.println("Thời gian chạy useString(): " + (endTime - startTime) + " ms");
    }

    public static void useStringBuffer() {
        long startTime = System.currentTimeMillis();

        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < 100_000; i++) {
            sb.append("Hello");
        }

        long endTime = System.currentTimeMillis();
        System.out.println("Thời gian chạy useStringBuffer(): " + (endTime - startTime) + " ms");
    }

    public static void contentAnalysis(String text) {
        int sentenceCount = 0;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == '.' || c == '?' || c == '!') {
                sentenceCount++;
            }
        }
        System.out.println("Số lượng câu trong đoạn văn: " + sentenceCount);

        StringBuffer sb = new StringBuffer(text);
        String o1 = "Java";
        String o2 = "Python";

        int index = sb.indexOf(o1);
        while (index != -1) {
            sb.replace(index, index + o1.length(), o2);
            index = sb.indexOf(o1, index + o2.length());
        }

        System.out.println("\nVăn bản sau khi thay thế:");
        System.out.println(sb.toString());
    }

    public static void main(String[] args) {
        System.out.println("1. SO SÁNH HIỆU NĂNG NỐI CHUỖI");
        useString();
        useStringBuffer();

        System.out.println("\n2. PHÂN TÍCH NỘI DUNG");
        String doanvan = "Viết chương trình thực hiện nối chuỗi văn bản.\n" +
                "Hàm 1 (useString): Tạo một chuỗi rỗng. Sử dụng vòng lặp for chạy 100.000 lần, mỗi lần cộng thêm chuỗi \"Hello\". Đo thời gian chạy bằng System.currentTimeMillis().\n" +
                "Hàm 2 (useStringBuffer): Sử dụng StringBuffer để làm việc tương tự (dùng hàm append). Đo thời gian chạy.\n" +
                "Hàm 3 (contentAnalysis): Cho một đoạn văn bản dài (có chứa ký tự đặc biệt, dấu câu...). Hãy dùng String hoặc StringBuffer để:\n" +
                "Đếm số lượng câu (dựa vào dấu chấm/chấm hỏi/chấm than).\n" +
                "Tìm và thay thế tất cả từ \"Java\" thành \"Python\" (Giả lập tính năng Find & Replace).\n";

        contentAnalysis(doanvan);
    }
}
