import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

class SumTask implements Callable<Integer> {
    private final int[] array;
    private final int start;
    private final int end;

    public SumTask(int[] array, int start, int end) {
        this.array = array;
        this.start = start;
        this.end = end;
    }

    @Override
    public Integer call() {
        int sum = 0;

        for (int i = start; i < end; i++) {
            sum += array[i];
        }

        return sum;
    }
}

public class ThreadPool {
    public static void main(String[] args)
            throws InterruptedException, ExecutionException {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Số phần tử phải lớn hơn 0.");
            scanner.close();
            return;
        }

        int[] array = new int[n];

        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextInt();
        }

        scanner.close();

        int k = Math.min(4, n);
        ExecutorService executor = Executors.newFixedThreadPool(k);

        try {
            List<Future<Integer>> futures = new ArrayList<>();

            int baseSize = n / k;
            int remainder = n % k;
            int start = 0;

            for (int i = 0; i < k; i++) {
                int size = baseSize;

                if (i < remainder) {
                    size++;
                }

                int end = start + size;

                Callable<Integer> task = new SumTask(array, start, end);
                Future<Integer> future = executor.submit(task);

                futures.add(future);
                start = end;
            }

            int total = 0;

            for (Future<Integer> future : futures) {
                total += future.get();
            }

            System.out.println("Tổng của mảng: " + total);
        } finally {
            executor.shutdown();
        }
    }
}