class Worker implements Runnable {
    // volatile bảo đảm luồng Worker nhìn thấy thay đổi running từ luồng main để dừng.
    // Nếu không có volatile, Worker có thể không thấy running đã được đổi thành
    // false và tiếp tục chạy.
    private volatile boolean running = true;

    public void stop() {
        running = false;
    }

    @Override
    public void run() {
        while (running) {
            System.out.println("Working...");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        System.out.println("Worker đã dừng.");
    }
}

public class Volatile {
    public static void main(String[] args) throws InterruptedException {
        Worker worker = new Worker();
        Thread thread = new Thread(worker);

        thread.start();

        Thread.sleep(1000);

        worker.stop();

        thread.join();

        System.out.println("Main kết thúc.");
    }
}