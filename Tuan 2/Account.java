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
        this.history = history;
    }

    public void addTransaction(Transaction t) {

    }


}