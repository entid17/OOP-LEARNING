import java.util.concurrent.locks.ReentrantLock;

class Counter {
    private int value = 0;
    private final ReentrantLock lock = new ReentrantLock();
    //Luôồng phải dùng chung đối tượng này thì mới bảo vệ được cùng
    //một bộ đếm

    public void increment() {
        lock.lock();
        //Xin giữ khóa: - Nếu khóa đang rảnh: Luồng lấy khóa rồi tiếp tục
        //              - Nếu khóa do luồng khác giữ: Luồng hiện tại chờ
        try { //Bắt đầu thao tác bảo vệ khóa
            value++; //Các luồng không thể đồng thời tăng được
        } finally {
            lock.unlock(); //Nhả khóa để luồng khác lấy và cập nhật bộ đếm
        }
    }

    public boolean tryIncrement() { //Phương thức tăng bộ đếm
        if (!lock.tryLock()) {
            return false;
        }

        try {
            value++;
            return true;
        } finally {
            lock.unlock();
        }
    }

    public int getValue() {
        return value;
    }
}

public class Lock {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("--- Sử dụng lock() ---");
        runCounter(false);

        System.out.println("\n--- Sử dụng tryLock() ---");
        runCounter(true);
    }

    private static void runCounter(boolean useTryLock)
            throws InterruptedException {
        Counter counter = new Counter();
        Thread[] threads = new Thread[4];

        Runnable task = () -> {
            int failedAttempts = 0;

            for (int i = 0; i < 10000; i++) {
                if (useTryLock) {
                    if (!counter.tryIncrement()) {
                        failedAttempts++;
                    }
                } else {
                    counter.increment();
                }
            }

            if (useTryLock) {
                System.out.println(Thread.currentThread().getName()
                        + ": không lấy được khóa "
                        + failedAttempts + " lần.");
            }
        };

        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(task, "Thread-" + (i + 1));
            threads[i].start();
        }

        for (Thread thread : threads) {
            thread.join();
        }

        System.out.println("Giá trị cuối cùng: " + counter.getValue());
    }
}