import java.util.Scanner;

class Employees {
    private String name;
    private double baseSalary;

    public Employees(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public String getName() {
        return name;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public double calculateBonus() {
        return 0.1 * baseSalary;
    }
}

class Developer extends Employees {
    private int overtimeHours;

    public Developer(String name, double baseSalary, int overtimeHours) {
        super(name, baseSalary);
        this.overtimeHours = overtimeHours;
    }

    public double calculateBonus() {
        return 0.1 * getBaseSalary() + (overtimeHours * 200000);
    }
}

class Tester extends Employees {
    private int bugsFound;

    public Tester(String name, double baseSalary, int bugsFound) {
        super(name, baseSalary);
        this.bugsFound = bugsFound;
    }

    public double calculateBonus() {
        return 0.1 * getBaseSalary() + (bugsFound * 50000);
    }
}

class Main3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;

        int n = sc.nextInt();
        Employees[] employees = new Employees[n];

        for (int i = 0; i < n; i++) {
            String type = sc.next();
            String name = sc.next();
            double baseSalary = sc.nextDouble();

            if (type.equals("E")) {
                employees[i] = new Employees(name, baseSalary);
            } else if (type.equals("D")) {
                int overtime = sc.nextInt();
                employees[i] = new Developer(name, baseSalary, overtime);
            } else if (type.equals("T")) {
                int bugs = sc.nextInt();
                employees[i] = new Tester(name, baseSalary, bugs);
            }
        }

        for (Employees emp : employees) {
            System.out.println(emp.getName() + " - Bonus: " + emp.calculateBonus());

            if (emp instanceof Developer) {
                System.out.println("Tặng khóa học AWS");
            } else if (emp instanceof Tester) {
                System.out.println("Tặng tool Test");
            }
        }

        sc.close();
    }
}
