import java.util.HashMap; //Check key - value (đối tượng)
import java.util.Map; //Khai báo bieens chứa key - value (kiểu biến)
import java.util.concurrent.locks.ReentrantReadWriteLock;
//Lớp ReentrantReadWriteLock cung cấp khóa readLock() và writeLock()
//readLock() - chỉ đọc dữ liệu - giúp nhiều luồng có thể giữ khóa đọc
//writeLock() - thay đổi dữ liệu - giúp 1 luồng giữ khóa lúc ghi, các luồng khác chờ

class BookStore {
    private final Map<String, Integer> stock = new HashMap<>(); //Tạo HashMap có tên sách và số lượng sách
    private final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();
    //Tạo bộ khóa đọc ghi lock - các phương thức dùng chung khóa --> thao tác đọc ghi phối hợp với nhau

    public int getStock(String title) {
        lock.readLock().lock(); //Lấy khóa đọc thuộc bộ khóa lock rồi xin giữ khóa đọc đó
        try {
            int quantity = stock.getOrDefault(title, 0);
            System.out.println(Thread.currentThread().getName()
                    + " đọc: " + title + " còn " + quantity + " cuốn");
            return quantity;
        } finally {
            lock.readLock().unlock();
        }
    }

    public void addBook(String title, int qty) {
        if (qty <= 0) {
            throw new IllegalArgumentException("Số lượng nhập phải lớn hơn 0.");
        }

        lock.writeLock().lock();
        try {
            int current = stock.getOrDefault(title, 0);
            int updated = current + qty;
            stock.put(title, updated);
            System.out.println(Thread.currentThread().getName()
                    + " nhập " + qty + " cuốn " + title
                    + " → còn " + updated + " cuốn");
        } finally {
            lock.writeLock().unlock();
        }
    }

    public boolean borrow(String title, int qty) {
        if (qty <= 0) {
            throw new IllegalArgumentException("Số lượng mượn phải lớn hơn 0.");
        }

        lock.writeLock().lock();
        try {
            int current = stock.getOrDefault(title, 0);

            if (current < qty) {
                System.out.println(Thread.currentThread().getName()
                        + " không mượn được " + qty + " cuốn " + title
                        + " vì chỉ còn " + current + " cuốn");
                return false;
            }

            int updated = current - qty;
            stock.put(title, updated);
            System.out.println(Thread.currentThread().getName()
                    + " mượn " + qty + " cuốn " + title
                    + " → còn " + updated + " cuốn");
            return true;
        } finally {
            lock.writeLock().unlock();
        }
    }
}

public class Adapter {
    public static void main(String[] args) throws InterruptedException {
        BookStore store = new BookStore();

        store.addBook("Java", 10);
        store.addBook("Python", 5);

        Runnable readerTask = () -> {
            for (int i = 0; i < 5; i++) {
                store.getStock("Java");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        };

        Thread reader1 = new Thread(readerTask, "Đọc-1");
        Thread reader2 = new Thread(readerTask, "Đọc-2");
        Thread reader3 = new Thread(readerTask, "Đọc-3");

        Thread writer1 = new Thread(() -> {
            for (int i = 0; i < 3; i++) {
                store.addBook("Java", 2);
                try {
                    Thread.sleep(150);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }, "Ghi-Nhập");

        Thread writer2 = new Thread(() -> {
            for (int i = 0; i < 3; i++) {
                store.borrow("Java", 1);
                try {
                    Thread.sleep(120);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }, "Ghi-Mượn");

        System.out.println("\n--- BẮT ĐẦU CHẠY CÁC LUỒNG ---");

        reader1.start();
        reader2.start();
        reader3.start();
        writer1.start();
        writer2.start();

        reader1.join();
        reader2.join();
        reader3.join();
        writer1.join();
        writer2.join();

        System.out.println("\n--- TẤT CẢ LUỒNG ĐÃ KẾT THÚC ---");

        int finalStock = store.getStock("Java");
        System.out.println("Kết quả cuối: " + finalStock + " cuốn Java.");
    }
}