public class Bai8 {
    public static boolean isPalindrome(int n) {
        if (n < 0) return false;
        if (n >= 0 && n%10 == 0) return false;
        int org = n;
        long dao = 0;
        while (n != 0) {
            int du = n % 10;
            dao = dao * 10 + du;
            n = n / 10;
        }
         return dao == org;
    }

    public static void main (String[] args) {
        Bai8 kq = new Bai8();
        System.out.println(kq.isPalindrome(-12345));
        System.out.println(kq.isPalindrome(135790));
        System.out.println(kq.isPalindrome(9878789));
    }
}
