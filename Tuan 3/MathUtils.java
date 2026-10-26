public class MathUtils {

    public int sum(int a, int b) {
        return a + b;
    }
}

class AdvancedMath extends MathUtils {
    public int sum(int a, int b){
        return a + b + 10;
    }

    public double sum(double a, double b){
        return a + b;
    }

    public static void main(String args[]) {
        MathUtils m = new AdvancedMath();
        System.out.println(m.sum(5, 5)); // (A)
        // System.out.println(m.sum(5.5, 5.5)); // (B)
    }
}


//(A).    Kết quả ở dòng A ra 20, vì theo cơ chế đa hình cùng với việc ghi đè, mặc dù biến tham chiếu m được gọi
//ở lớp cha, Java sẽ gọi phương thức đã được override <trừ khi sử dụng super.MathUtils>

//(B).    Bị lỗi vì ở lớp MathUtils, không có thuộc tính nào mang kiểu dữ liệu double mà ở hàm Main lại gọi phương
//thức sum(double, double) nên gây ra lỗi



