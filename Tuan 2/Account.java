class Transaction {
    private final String transactionId;
    private final double amount;
    private final String timestamp;

    public Transaction(String transactionId, double amount, String timestamp) {
        this.transactionId = transactionId;
        this.amount = amount;
        this.timestamp = timestamp;
    }

    public String getTransactionId() {return this.transactionId;}
    public double getAmount() {return this.amount;}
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