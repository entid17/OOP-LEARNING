class Task implements Runnable {
    private final String name;
    private final long durationMs;

    public Task(String name, long durationMs) {
        this.name = name;
        this.durationMs = durationMs;
    }

    //Định nghĩa công việc cần phải làm là gì?
    @Override
    public void run() {
        System.out.println("Start " + name);

        try {
            Thread.sleep(durationMs);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }

        System.out.println("End " + name);
    }
}

public class Parallelism {
    public static void main(String[] args) throws InterruptedException {
        Task task1 = new Task("Task 1", 2000); //ND công việc 1
        Task task2 = new Task("Task 2", 3000); //ND công việc 2

        Thread thread1 = new Thread(task1); //Tạo đồng thời 2 luồng (chưa chạy công việc)
        Thread thread2 = new Thread(task2);

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        System.out.println("All tasks done.");
    }
}

//* main tạo 2 Task
//       ↓
//main tạo 2 Thread
//       ↓
//main gọi thread1.start() → thread1 thực hiện task1.run()
//       ↓
//main gọi thread2.start() → thread2 thực hiện task2.run()
//       ↓
//main gọi thread1.join()  → chờ thread1 kết thúc
//       ↓
//main gọi thread2.join()  → chờ thread2 kết thúc
//       ↓
//main in "All tasks done."
