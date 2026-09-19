public class Student {
    private long id;
    private String name;
    private String email;
    private double gpa;

    public Student() {
        this.id = 0;
        this.name = "No name";
        this.email = "No email";
        this.gpa = 0;
    }

    public Student(long id, String name) {
        this.id = id;
        this.name = name;
        this.email = "No email";
        this.gpa = 0;
    }

    public Student(Student other) {
        this.id = other.id;
        this.name = other.name;
        this.email = other.email;
        this.gpa = other.gpa;
    }

    public long getId() {return this.id;}
    public String getName() {return this.name;}
    public String getEmail() {return this.email;}
    public double getGpa() {return this.gpa;}

    public void setGpa(double gpa) {
        if (gpa < 0.0 || gpa > 4.0) {
            System.out.println("GPA không hợp lệ!");
        }
        else this.gpa = gpa;
    }

    public static void main (String args[]) {
        Student hs1 = new Student();
        Student hs2 = new Student(25020536, "Nguyen Van A");
        hs2.setGpa(-1.5);
        Student hs3 = new Student(hs2);
        System.out.println("Thong tin sv1: " + hs1.getId() + "," + hs1.getName() +","+hs1.getEmail()+ "," +hs1.getGpa());
        System.out.println("Thong tin sv2: " + hs2.getId() + "," + hs2.getName() +","+hs2.getEmail()+ "," +hs2.getGpa());
        System.out.println("Thong tin sv3: " + hs3.getId() + "," + hs3.getName() +","+hs3.getEmail()+ "," +hs3.getGpa());
    }
}
