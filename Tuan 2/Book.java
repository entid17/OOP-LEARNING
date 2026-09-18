public class Book {
    private String title;
    private String author;
    private double price;

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public boolean equals(Object obj) {
        if (this == obj) { // 2 biến đang trỏ cùng vào 1 quyển sách
            return true;
        }

        if (obj == null || this.getClass() != obj.getClass()) {
            // Đem so sánh với null hoặc một vật không phải là Book
            // Thêm .getClass() để kiểm tra xem tham số truyền vào có được tạo ra từ class Book không
            return false;
        }

        Book other = (Book) obj; // Ép kiểu về Book

         return this.price == other.price && this.title.equals(other.title) && this.author.equals(other.author);
         // Ép quy tắc so sánh nội dung bên trong thay vì địa chỉ
        }
    public static void main(String args[]) {
        Book sach1 = new Book("Truyen A", "Nguyen Van A",150.0);
        Book sach2 = new Book("Truyen A", "Nguyen Van A",150.0);
        System.out.println("Nếu so bằng ==: " + (sach1 == sach2));
        System.out.println("Nếu so sánh bằng equal sau khi override: " + (sach1.equals(sach2)));
    }
}

