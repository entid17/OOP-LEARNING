public class Bai9 {
    public static int sumOfDigits(int n) {
        int sum = 0;
        int num = n;
        if (num < 0 ) num = -num;
        while (num > 0) {
            sum += (num % 10);
            num /= 10;
        }
        return sum;
    }

    public static void main(String[] args) {
        Bai9 kq = new Bai9();
        System.out.println(kq.sumOfDigits(123456));
        System.out.println(kq.sumOfDigits(-123456));
        System.out.println(kq.sumOfDigits(0));
    }

}
