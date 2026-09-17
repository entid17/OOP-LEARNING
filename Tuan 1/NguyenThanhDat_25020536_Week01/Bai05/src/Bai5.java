public class Bai5 {
    public static int gcd(int a, int b){
        if (a < 0)  a = -a;
        if (b < 0) b = -b;
        while (b != 0) {
            int r = a % b;
            a = b;
            b = r;
        }
        return a;
    }

    public static void main(String[] args){
        Bai5 kq = new Bai5();
        System.out.println(kq.gcd(1,2));
        System.out.println(kq.gcd(67,88));
        System.out.println(kq.gcd(36,18));
        System.out.println(kq.gcd(160,-5));
    }
}
