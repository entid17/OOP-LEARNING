import java.util.Scanner;

interface IWorkable {
    void work();
}

abstract class Employee3 implements IWorkable {
    protected String id;
    protected String name;
    protected double baseSalary;

    public Employee3(String id, String name, double baseSalary) {
        this.id = id;
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public String getName() {
        return name;
    }

    public abstract double calculatePay();
}

class OfficeWorker extends Employee3 {
    public OfficeWorker(String id, String name, double baseSalary) {
        super(id, name, baseSalary);
    }

    public double calculatePay() {
        return baseSalary;
    }

    public void work() {
        System.out.println("Soạn thảo văn bản");
    }
}

class Technician extends Employee3 {
    private double overtimeHours;

    public Technician(String id, String name, double baseSalary, double overtimeHours) {
        super(id, name, baseSalary);
        this.overtimeHours = overtimeHours;
    }

    public double calculatePay() {
        return baseSalary + overtimeHours * 20000;
    }

    public void work() {
        System.out.println("Lắp đặt thiết bị");
    }
}

class Job {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextInt()) {
            sc.close();
            return;
        }

        int n = sc.nextInt();
        Employee3[] employees = new Employee3[n];

        for (int i = 0; i < n; i++) {
            String type = sc.next();
            String id = sc.next();
            String name = sc.next();
            double baseSalary = sc.nextDouble();

            if (type.equalsIgnoreCase("O")) {
                employees[i] = new OfficeWorker(id, name, baseSalary);
            } else if (type.equalsIgnoreCase("T")) {
                double overtimeHours = sc.nextDouble();
                employees[i] = new Technician(id, name, baseSalary, overtimeHours);
            }
        }

        double totalPay = 0;

        for (int i = 0; i < n; i++) {
            Employee3 emp = employees[i];
            double pay = emp.calculatePay();
            totalPay += pay;

            System.out.println(emp.getName() + " - Pay: " + pay);
            emp.work();
            System.out.println();
        }

        System.out.println("Total Pay = " + totalPay);

        sc.close();
    }
}