public class BankAccount {
    private final String accountNumber;
    private double balance;
    public String ownerName;

    public BankAccount(String accountNumber, String ownerName){
        this.accountNumber = accountNumber;
        this.ownerName =ownerName;
        this.balance = 0;
    }

    public BankAccount(String accountNumber, String ownerName, double balance){
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        if (balance < 0){
            this.balance = 0;
            System.out.println("Lỗi số dư truyền vào âm!");
        }
        else this.balance = balance;
    }

    public void deposit(double amount){
        if (amount > 0){
            this.balance += amount;
        }
        else System.out.println("Nạp tiền không hợp lệ");
    }

    public boolean withdraw(double amount){
        if (0 < amount && amount <= this.balance){
            this.balance -= amount;
            return true;
        }
        else return false;
    }

    public double getBalance(){
        return this.balance;
    }

    public static void main(String args[]){
        BankAccount account = new BankAccount("UET25020536", "NguyenThanhDat",100);
        account.deposit(-500);
        boolean lan1 = account.withdraw(500);
        boolean lan2 = account.withdraw(50);
        System.out.println("Số dư còn lại:" + account.getBalance());
    }
}
