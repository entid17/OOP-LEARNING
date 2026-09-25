/*                                       CODE TRƯỚC KHI SỬA
public class Personn {
    public String name;
    public String dob;

    public Personn() {
        System.out.println(" 1. Person is created ");
     }
}
 class Employeee extends Personn {
    public double salary;

    public Employeee() {
        System.out.println(" 2. Employee is created ");
    }
}

 class Manager extends Employeee {
    public String department;

    public Manager() {
        System.out.println(" 3. Manager is created ");
    }

    public static void main(String args[]) {
        Manager m = new Manager();
    }
}  */

//                                         CODE SAU KHI SỬA

class Personn {
    public String name;
    public String dob;

    public Personn(String name) {
        this.name = name;
        System.out.println("1. Person is created");
    }
}

class Employeeee extends Personn {
    public double salary;

    public Employeeee() {
        super("null");
        System.out.println("2. Employee is created");
    }
}

class Manager extends Employeeee {
    public String department;

    public Manager() {
        super();
        System.out.println("3. Manager is created");
    }

    public static void main(String[] args) {
        Manager m = new Manager();
    }
}




