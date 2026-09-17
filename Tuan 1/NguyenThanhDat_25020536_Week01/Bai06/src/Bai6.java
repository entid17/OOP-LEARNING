public class Bai6 {
    public static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
    public static void main (String[] args){
        Bai6 kq = new Bai6();
        System.out.println(kq.isPrime(1));
        System.out.println(kq.isPrime(-55));
        System.out.println(kq.isPrime(999999));
        System.out.println(kq.isPrime(-987654));
        System.out.println(kq.isPrime(17));

    }
}
