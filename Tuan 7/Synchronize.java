class AnotherBankAccount {
    private int balance = 0;

    public synchronized void deposit(int amount) {
        balance += amount;
    }

    public synchronized void withdraw(int amount) {
        balance -= amount;
    }

    //Với việc có synchronized, luồng đầu tiên chạy và cập nhật xong rồi mới tiến đến
    //luồng thứ hai

    //Nếu không có, 2 luồng sẽ tự động ghi đè lên nhau, gây ra sai kết quả kì vọng
    public int getBalance() {
        return balance;
    }
}

public class Synchronize {
    public static void main(String[] args)
            throws InterruptedException {

        AnotherBankAccount account = new AnotherBankAccount();

        Thread threadA = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                account.deposit(100);
            }
        });

        Thread threadB = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                account.withdraw(100);
            }
        });

        threadA.start();
        threadB.start();

        threadA.join();
        threadB.join();

        System.out.println("Final balance: " + account.getBalance());
    }
}


//NOTE: Nêu không đồng bộ, cả 2 luồng có thể vừa đọc số dư = 0, rồi luồng A + 100, luồng B - 100, luồng A ghi thành 100
// nhưng B lại ghi là -100
//A chạy trước, B chạy sau