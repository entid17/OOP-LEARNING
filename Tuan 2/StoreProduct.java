// File: StoreProduct.java
import java.util.Scanner;

public class StoreProduct {
    // 1. Instance Fields (Các thuộc tính độc lập của từng sản phẩm)
    private String name;
    private double price;
    private int quantity;
    private double discount;

    // 2. Static Fields (Thuộc tính tĩnh dùng chung cho toàn bộ hệ thống)
    private static double taxRate = 0.1;
    private static double totalRevenue = 0.0;

    // 3. Constructor khởi tạo đủ 4 thông số của một sản phẩm
    public StoreProduct(String name, double price, int quantity, double discount) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.discount = discount;
    }

    // 4. Các phương thức (Methods)

    // Cập nhật mức thuế VAT dùng chung
    public static void updateTaxRate(double newRate) {
        taxRate = newRate;
    }

    // Getter cho biến tĩnh totalRevenue
    public static double getTotalRevenue() {
        return totalRevenue;
    }

    // Tính giá cuối cùng: finalPrice = (price - discount) x (1 + taxRate)
    public double calculateFinalPrice() {
        return (this.price - this.discount) * (1 + taxRate);
    }

    // Cập nhật mức giảm giá riêng cho sản phẩm
    public void updateDiscount(double newDiscount) {
        this.discount = newDiscount;
    }

    // Xử lý giao dịch bán hàng
    public void sell(int amount) {
        if (amount <= this.quantity) {
            this.quantity -= amount;
            double revenue = amount * calculateFinalPrice();
            totalRevenue += revenue; // Cộng dồn vào quỹ chung
            System.out.println("Đã bán " + amount + " sản phẩm '" + this.name + "'. Doanh thu: " + revenue + ". Tồn kho còn: " + this.quantity);
        } else {
            // Xuất lỗi ra luồng lỗi chuẩn System.err theo đúng yêu cầu bài giảng
            System.err.println("Không đủ hàng trong kho cho sản phẩm: " + this.name);
        }
    }

    // 5. Hàm main thực thi kịch bản Standard IO
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // --- Nhập liệu cho sản phẩm 1 ---
        System.out.println("Nhập thông tin sản phẩm 1 (Tên, Giá, Số lượng, Giảm giá):");
        String name1 = scanner.nextLine();
        double price1 = scanner.nextDouble();
        int quantity1 = scanner.nextInt();
        double discount1 = scanner.nextDouble();
        StoreProduct p1 = new StoreProduct(name1, price1, quantity1, discount1);

        scanner.nextLine(); // Dọn sạch bộ đệm trước khi nhập chuỗi tiếp theo

        // --- Nhập liệu cho sản phẩm 2 ---
        System.out.println("Nhập thông tin sản phẩm 2 (Tên, Giá, Số lượng, Giảm giá):");
        String name2 = scanner.nextLine();
        double price2 = scanner.nextDouble();
        int quantity2 = scanner.nextInt();
        double discount2 = scanner.nextDouble();
        StoreProduct p2 = new StoreProduct(name2, price2, quantity2, discount2);

        // --- Thực hiện giao dịch ---
        System.out.print("\nNhập số lượng muốn mua cho p1: ");
        int buyAmount1 = scanner.nextInt();
        p1.sell(buyAmount1);

        System.out.print("Nhập số lượng muốn mua cho p2: ");
        int buyAmount2 = scanner.nextInt();
        p2.sell(buyAmount2);

        // --- Kiểm tra tính chất Static ---
        System.out.println("\n--- KIỂM TRA TÍNH CHẤT STATIC ---");
        // i. In giá cuối cùng ban đầu (thuế mặc định 10%)
        System.out.println("Giá cuối p1 (Thuế 10%): " + p1.calculateFinalPrice());
        System.out.println("Giá cuối p2 (Thuế 10%): " + p2.calculateFinalPrice());

        // ii. Giảm thuế VAT xuống 8% (gọi qua tên lớp StoreProduct)
        System.out.println("\n> Đang cập nhật thuế toàn hệ thống xuống 8%...");
        StoreProduct.updateTaxRate(0.08);
        System.out.println("Giá cuối p1 (Thuế 8%): " + p1.calculateFinalPrice());
        System.out.println("Giá cuối p2 (Thuế 8%): " + p2.calculateFinalPrice());

        // iii. Chỉ giảm giá riêng của sản phẩm p1
        System.out.println("\n> Cập nhật giảm giá riêng cho p1 lên 10.0...");
        p1.updateDiscount(10.0);
        System.out.println("Giá cuối p1 (Sau khi giảm giá riêng): " + p1.calculateFinalPrice());
        System.out.println("Giá cuối p2 (Không bị ảnh hưởng): " + p2.calculateFinalPrice());

        // In tổng doanh thu toàn hệ thống
        System.out.println("\nTổng doanh thu toàn hệ thống: " + StoreProduct.getTotalRevenue());

        scanner.close();
    }
}