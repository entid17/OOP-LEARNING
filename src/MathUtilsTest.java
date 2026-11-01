
public class MathUtilsTest {
    public static void main(String[] args) {

        // EP
        System.out.println("EP: ");
        System.out.println(NewMathUtils.max(10, 5) == 10);
        System.out.println(NewMathUtils.max(5, 10) == 10);
        System.out.println(NewMathUtils.max(7, 7) == 7);

        // BVA
        System.out.println("BVA: ");
        System.out.println(
                NewMathUtils.max(Integer.MIN_VALUE, 0) == 0
        );
        System.out.println(
                NewMathUtils.max(Integer.MAX_VALUE, 0)
                        == Integer.MAX_VALUE
        );
    }
}
