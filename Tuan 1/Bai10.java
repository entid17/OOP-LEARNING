public class Bai10 {
    public int secondLargest(int[] arr) {
        if (arr == null || arr.length < 2) {
            return -1;
        }
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for (int num : arr) {
            if (num > first) {
                second = first;
                first = num;
            } else if (num < first && num > second) {
                second = num;
            }
        }
        if (second == Integer.MIN_VALUE) {
            return -1;
        }
        return second;
    }
    public static void main(String[] args) {
        Bai10 kq = new Bai10();
        int[] a1 = {1, 3, 5, 4, 2};
        System.out.println("a1: " + kq.secondLargest(a1));
        int[] a2 = {5, 5, 4, 3, 2};
        System.out.println("a2: " + kq.secondLargest(a2));
        int[] a3 = {10};
        System.out.println("a3: " + kq.secondLargest(a3));
        int[] a4 = {7, 7, 7, 7};
        System.out.println("a4: " + kq.secondLargest(a4));
        int[] a5 = {-5, -2, -10, -1};
        System.out.println("a5: " + kq.secondLargest(a5));
    }
}