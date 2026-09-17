public class NumberWrapper {
    public int value;

    public NumberWrapper(int value) {
        this.value = value;
    }

    public int getValue() {return this.value;}

    public void setValue(int value) {this.value = value;}

    public static void swap(NumberWrapper a, NumberWrapper b) {
        //Phải thêm static để hàm main có thể gọi được do main không thể gọi phương thức non-static trong cùng 1 class
        NumberWrapper temp = a;
        a = b;
        b = temp;
    }

    public static void main(String args[]) {
        NumberWrapper n1 = new NumberWrapper(5);
        NumberWrapper n2 = new NumberWrapper(10);
        swap(n1, n2);
        System.out.println("n1 =" + n1.getValue());
        System.out.println("n2 =" + n2.getValue());
    }
}
