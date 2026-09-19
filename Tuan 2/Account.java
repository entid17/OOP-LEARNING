class Transaction {
    private final String transactionId;
    private final double amount;        // Dùng final để gọi tham số 1 lần, tránh gọi lần tiếp theo
    private final String timestamp;     // (*Đảm bảo không ai có thể sửa đổi dữ liệu của Transaction sau khi gọi constructor)


    public Transaction(String transactionId, double amount, String timestamp) {
        this.transactionId = transactionId;
        this.amount = amount;
        this.timestamp = timestamp;
    }

    public String getTransactionId() {return this.transactionId;}
    public double getAmount() {return this.amount;}          // Sử dụng getter thay vì setter để chi cho phép đọc chứ không được ghi/thay đổi
    public String getTimestamp() {return this.timestamp;}
}

public class Account {
    private String accountId;
    private double balance;
    private Transaction[] history;

    public Account(String accountId, double balance, Transaction[] history) {
        this.accountId = accountId;
        this.balance = balance;
        this.history = new Transaction[0];  //Khởi tạo 1 mảng rỗng
    }

    public void addTransaction(Transaction t) {
        this.balance += t.getAmount();    // 1. Cập nhật số dư tài khoản

        Transaction[] newHistory = new Transaction[this.history.length + 1]; //Tạo mảng mới lớn hơn mảng cũ 1 ô

        for (int i = 0; i < this.history.length; i++) {     //Chép toàn bộ giao dịch từ mảng cũ sang mảng mới
            newHistory[i] = this.history[i];
        }

        newHistory[newHistory.length - 1] = t;    //Nhét giao dịch mới vào ô cuối cùng của mảng mới

        this.history = newHistory;    // Gán lại tham chiếu history của Account sang mảng mới
    }

    public Transaction[] getHistory() {
        Transaction[] copy = new Transaction[this.history.length];

        for (int i = 0; i < this.history.length; i++) {
            Transaction t = this.history[i];
            copy[i] = new Transaction(t.getTransactionId(), t.getAmount(), t.getTimestamp());  // 2. Deep copy từng phần tử
        }
        return copy;
    }

    public static void main(String[] args) {
        Account acc = new Account("ACC001", 1000.0, new Transaction[0]);
        acc.addTransaction(new Transaction("T01", 200.0, "08:30"));
        acc.addTransaction(new Transaction("T02", 500.0, "09:15"));

        System.out.println("=== DỮ LIỆU BAN ĐẦU TRONG TÀI KHOẢN ===");
        Transaction[] originalList = acc.getHistory();
        for (Transaction t : originalList) {
            System.out.println(t.getTransactionId() + " - Tiền: " + t.getAmount());
        }

        System.out.println("\n>>> Hacker lấy mảng qua getHistory() và bắt đầu phá hoại...");
        Transaction[] hackerList = acc.getHistory();

        hackerList[0] = null;

        System.out.println("\n=== KIỂM TRA LẠI DỮ LIỆU ACCOUNT SAU KHI BỊ TẤN CÔNG ===");
        Transaction[] verifiedList = acc.getHistory();
        for (Transaction t : verifiedList) {
            if (t != null) {
                System.out.println(t.getTransactionId() + " - Tiền: " + t.getAmount());
            } else {
                System.out.println("Giao dịch bị null!");
            }
        }
    }



}