public class Bai7 {
    public static int reverse(int n) {
        int k = 0;
        while (n != 0) {
            int socuoi = n % 10;
            k = k * 10 + socuoi;
            n = n / 10;
        }
        if (k > Integer.MAX_VALUE || k < Integer.MIN_VALUE) return 0;

        return k;
    }

    public static void main(String[] args) {
        Bai7 kq = new Bai7();
        System.out.println(kq.reverse(-12345));
        System.out.println(kq.reverse(111110));
        System.out.println(kq.reverse(195783599));

    }
}
