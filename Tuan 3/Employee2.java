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
    public static void main(String args[]) {
        Employee[] emp = new Employee[3];
    }
}