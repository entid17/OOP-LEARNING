import java.util.Scanner;

abstract class Employee2 {
    public String name;
    public int day;
    public int month;
    public int year;
    public String msnv;

    public Employee2(String name) {
        this.name = name;
    }

    public abstract double salary();

    public abstract String getEmp();
}

class FullTimeEmployee extends Employee2 {
    public double baseSalary;
    public double bonus;
    public double penalty;


    public FullTimeEmployee(String name, double baseSalary, double bonus, double penalty) {
        super(name);
        this.baseSalary = baseSalary;
        this.bonus = bonus;
        this.penalty = penalty;
    }

    public double salary() {
        return baseSalary + (bonus - penalty);
    }

    public String getEmp() {return "Full-time";}
}

class PartTimeEmployee extends Employee2 {
    public double workingHours;
    public double hourlyRate;

    public PartTimeEmployee(String name, double workingHours, double hourlyRate) {
        super(name);
        this.workingHours = workingHours;
        this.hourlyRate = hourlyRate;
    }

    public double salary() {
        return workingHours * hourlyRate;
    }

    public String getEmp() {return "Part-time";}
}

class Board {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        sc.nextLine();

        Employee2[] emp = new Employee2[n];

        for (int i = 0; i < n; i++) {
            String line = sc.nextLine();
            String[] parts = line.split("\"");

            String type = parts[0].trim();
            String name = parts[1];

            Scanner scNum = new Scanner(parts[2]);

            if (type.equalsIgnoreCase("F")) {
                double baseSalary = scNum.nextDouble();
                double bonus = scNum.nextDouble();
                double penalty = scNum.nextDouble();
                emp[i] = new FullTimeEmployee(name, baseSalary, bonus, penalty);
            } else if (type.equalsIgnoreCase("P")) {
                double workingHours = scNum.nextDouble();
                double hourlyRate = scNum.nextDouble();
                emp[i] = new PartTimeEmployee(name, workingHours, hourlyRate);
            }
            scNum.close();
        }

        for (int i = 0; i < n; i++) {
            if (emp[i] != null) {
                System.out.println(emp[i].name + " - " + emp[i].getEmp() + " - " + emp[i].salary());
            }
        }

        sc.close();
    }
}