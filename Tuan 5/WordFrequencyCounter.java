import java.util.*;

public class WordFrequencyCounter {

    public static void main(String[] args) {
        String text = "Mục tiêu: Kết hợp String xử lý, Map để đếm và List để sắp xếp.\n" +
                "Mô tả: Cho một đoạn văn bản tiếng Anh rất dài (khoảng 1 trang A4).\n" +
                "Chuẩn hóa: Chuyển về chữ thường, bỏ dấu câu (phẩy, chấm, ngoặc kép...).\n" +
                "Đếm từ: Sử dụng HashMap<String, Integer> để đếm số lần xuất hiện của từng từ.\n" +
                "Nếu từ chưa có trong Map -> put (word, 1).\n" +
                "Nếu từ đã có -> put (word, value cũ + 1).\n" +
                "Sắp xếp & Thống kê:\n" +
                "Tìm từ xuất hiện nhiều nhất.\n" +
                "Liệt kê các từ chỉ xuất hiện đúng 1 lần (Unique words).\n";

        String cleanedText = text.toLowerCase().replaceAll("[^a-z0-9\\s]", " ");

        String[] words = cleanedText.trim().split("\\s+");

        Map<String, Integer> wordFrequency = new HashMap<>();

        for (String word : words) {
            if (word.isEmpty()) {
                continue;
            }
            if (!wordFrequency.containsKey(word)) {
                wordFrequency.put(word, 1);
            } else {
                wordFrequency.put(word, wordFrequency.get(word) + 1);
            }
        }

        List<Map.Entry<String, Integer>> entryList = new ArrayList<>(wordFrequency.entrySet());

        entryList.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue()));

        System.out.println("TỪ XUẤT HIỆN NHIỀU NHẤT");
        if (!entryList.isEmpty()) {
            int maxFrequency = entryList.get(0).getValue();
            for (Map.Entry<String, Integer> entry : entryList) {
                if (entry.getValue() == maxFrequency) {
                    System.out.println("- Từ: \"" + entry.getKey() + "\" (" + entry.getValue() + " lần)");
                } else {
                    break;
                }
            }
        }

        System.out.println("\nDANH SÁCH TỪ CHỈ XUẤT HIỆN ĐÚNG 1 LẦN");
        List<String> uniqueWords = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : entryList) {
            if (entry.getValue() == 1) {
                uniqueWords.add(entry.getKey());
            }
        }

        System.out.println("Tổng số từ duy nhất: " + uniqueWords.size());
        System.out.println(uniqueWords);

        System.out.println("\nBẢNG TẦN SUẤT CHI TIẾT");
        for (Map.Entry<String, Integer> entry : entryList) {
            System.out.printf("%-15s : %d lần\n", entry.getKey(), entry.getValue());
        }
    }
}