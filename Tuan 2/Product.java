public class Product {
    private String id;
    private String name;
    private double price;

    public Product(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String getId() {return this.id;}
    public String getName() {return this.name;}
    public double getPrice() {return this.price;}

    public void setPrice(double price) {this.price = price;}

    public static void main(String args[]) {
        Product sp1 = new Product("12345A", "Laptop", 1000);
        Product sp2 = new Product("12345B", "Bàn phím", 50);
        Product[] arr = {sp1, sp2};
        Inventory kho = new Inventory(arr);
        arr[0].setPrice(5000);
        kho.displayInventory();
    }
}

class Inventory {
    public Product[] items;

    public Inventory(Product[] initialitems) {
        this.items = initialitems;
    }

    public void displayInventory() {
        System.out.println("DANH SÁCH SẢN PHẨM TRONG KHO");
        for (int i = 0; i < this.items.length; i++) {
            Product p = this.items[i];
            System.out.println("ID: " + p.getId() + " | Name: " + p.getName() + " | Price: " + p.getPrice());
        }
    }
}
