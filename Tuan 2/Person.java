public class Person {
    private String name;
    private Person me;

    public Person(String name) {
        this.name = name;
    }

    public String getName() {return this.name;}
    public Person getMe() {return this.me;}

    public void setMe(Person other) {this.me = other;}

    public static void main(String args[]) {
        Person p = new Person("Nguyen Van A");
        p.setMe(p);
        System.out.println(p.getMe().getName());
        p = null;
    }
}


//1. Sau khi setMe(p), chỉ có 1 đối tượng Person trong bộ nhớ
//2. Không bị xóa ngay lập tức
//3. Person không thể truy cập lại, vì sau khi p được gán = null, chương trình không thể nhận diện
//được địa chỉ dân tới đối tượng do đó không thể tái sử dụng
//4.
// ** Trước khi p = null:
//        STACK                                   HEAP
// | Biến p + địa chỉ|  -----------------> | Đối tượng Person|
//                                                  |-----> Tự trỏ lại chính nó

// ** Sau khi p = null:
//        STACK                                   HEAP
// | Biến p (lúc này là null)| -------------> | Đối tượng person| ---> Đang chờ GC dọn dẹp
//                                                     |-----> Không tự trỏ được



