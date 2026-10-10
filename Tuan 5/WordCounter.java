import java.util.HashMap;
import java.util.Map;

public class WordCounter {
    private Map<String, Integer> wordFrequency;

    public WordCounter() {
        this.wordFrequency = new HashMap<>();
    }

    public void analyze(String text) {
        if (text == null || text.trim().isEmpty()) {
            return;
        }

        String cleanedText = text.toLowerCase().replaceAll("[^a-z0-9\\s]", " ");

        String[] words = cleanedText.trim().split("\\s+");

        for (String word : words) {
            if (word.isEmpty()) {
                continue;
            }
            if (wordFrequency.containsKey(word)) {
                wordFrequency.put(word, wordFrequency.get(word) + 1);
            } else {
                wordFrequency.put(word, 1);
            }
        }
    }

    public void displayResult() {
        System.out.println("DANH SÁCH CÁC TỪ VÀ TẦN SUẤT XUẤT HIỆN");
        for (Map.Entry<String, Integer> entry : wordFrequency.entrySet()) {
            System.out.printf("- %-10s : %d lần\n", entry.getKey(), entry.getValue());
        }
    }

    public void findMostFrequentWord() {
        if (wordFrequency.isEmpty()) {
            System.out.println("Chưa có dữ liệu để phân tích.");
            return;
        }

        int maxCount = 0;
        for (int count : wordFrequency.values()) {
            if (count > maxCount) {
                maxCount = count;
            }
        }

        System.out.println("\nTỪ KHÓA CHÍNH (XUẤT HIỆN NHIỀU NHẤT)");
        for (Map.Entry<String, Integer> entry : wordFrequency.entrySet()) {
            if (entry.getValue() == maxCount) {
                System.out.println("-> Từ: \"" + entry.getKey() + "\" với " + maxCount + " lần xuất hiện.");
            }
        }
    }

    public static void main(String[] args) {
        String input = " Bạn cần xây dựng một công cụ phân tích văn bản cho một bài báo tiếng Anh. Công cụ này cần đếm xem mỗi từ xuất hiện " +
                "bao nhiêu lần để tìm ra \"từ khóa\" chính của bài báo.\n";

        WordCounter counter = new WordCounter();
        counter.analyze(input);
        counter.displayResult();
        counter.findMostFrequentWord();
    }
}
