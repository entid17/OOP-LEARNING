import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Students {
    private String id;
    private String name;
    private double gpa;

    public Students(String id, String name, double gpa) {
        this.id = id;
        this.name = name;
        this.gpa = gpa;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getGpa() {
        return gpa;
    }

    public String toString() {
        return id + " " + name + " " + gpa;
    }
}

interface Operation<T> {
    T execute(T a, T b);
}

class Lambda {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextInt()) {
            sc.close();
            return;
        }

        int n = sc.nextInt();
        List<Students> students = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String id = sc.next();
            String name = sc.next();
            double gpa = sc.nextDouble();
            students.add(new Students(id, name, gpa));
        }

        students.removeIf(student -> student.getGpa() < 5.0);

        students.sort((s1, s2) -> s1.getName().compareTo(s2.getName()));

        System.out.println(" Danh sách sinh viên sau khi lọc và sắp xếp");
        for (Students s : students) {
            System.out.println(s);
        }

        System.out.println("\nThử nghiệm Functional Interface Operation ");
        Operation<Double> add = (a, b) -> a + b;
        Operation<Double> subtract = (a, b) -> a - b;
        Operation<Double> multiply = (a, b) -> a * b;
        Operation<Double> divide = (a, b) -> b != 0 ? a / b : Double.NaN;

        double x = 10.0;
        double y = 2.0;

        System.out.println("Cộng: " + add.execute(x, y));
        System.out.println("Trừ: " + subtract.execute(x, y));
        System.out.println("Nhân: " + multiply.execute(x, y));
        System.out.println("Chia: " + divide.execute(x, y));

        sc.close();
    }
}
