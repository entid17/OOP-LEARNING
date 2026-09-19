class MyDate {
    private int day, month, year;

    public MyDate(int day,int month,int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    public MyDate(MyDate other) {
        this.day = other.day;
        this.month = other.month;  //Deep Copy
        this.year = other.year;
    }
    //Thêm getter để có thể in ra được ngày/ tháng/ năm
    public int getDay() { return this.day;}
    public int getMonth() { return this.month;}
    public int getYear() { return this.year;}
}

public class Employee {
    public String name;
    private MyDate birthday;

    public Employee(String name, MyDate birthday) {
        this.name = name;
        this.birthday = new MyDate(birthday);
    }

    public Employee(Employee other) {
        this.name = other.name;
        this.birthday = new MyDate(other.birthday);
        //Deep Copy: Nếu chỉ gọi other.birthday như thông thường, chúng sẽ trỏ vào cùng 1 ô nhớ, do đó
        //có thể làm thay đổi tham số khi gọi copy (vi phạm đề bài)
        //Nên tạo luôn một birthday mới để sinh ra thêm 1 ô nhớ độc lập, thuận tiện hơn cho việc copy
        //mà không làm thay đổi giá trị cũ
    }

    public static void main(String args[]) {
        MyDate date1 = new MyDate(1,1,2000);
        Employee emp1 = new Employee("Nguyen Van A", date1);
        Employee emp2 = new Employee(emp1);
        emp1.birthday = new MyDate(2,2,2022);
        System.out.println("Ngay sinh cua emp2: " + emp2.birthday.getDay() + "/" + emp2.birthday.getMonth() + "/" + emp2.birthday.getYear());
        System.out.println("Ngay sinh cua emp1: " + emp1.birthday.getDay() + "/" + emp1.birthday.getMonth() + "/" + emp1.birthday.getYear());

    }


}
