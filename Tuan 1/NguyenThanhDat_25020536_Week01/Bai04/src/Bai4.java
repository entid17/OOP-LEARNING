public class Bai4 {
    public static long fibonacci(long n) {
        if (n<0) return -1;
        if (n==0) return 0;
        if (n==1) return 1;
        long x = 0;
        long y = 1;
        for (long i = 2; i <= n; i++){
            if (Long.MAX_VALUE  < x + y){
                return Long.MAX_VALUE;
            }
            long z = x + y;
            x = y;
            y = z;
        }
        return y;
    }
    public static void main(String[] args) {
        Bai4 kq = new Bai4();
        System.out.println(kq.fibonacci(0));
        System.out.println(kq.fibonacci(1));
        System.out.println(kq.fibonacci(2));
        System.out.println(kq.fibonacci(3));
        System.out.println(kq.fibonacci(4));
        System.out.println(kq.fibonacci(5));
    }
}
