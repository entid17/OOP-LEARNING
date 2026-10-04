import java.util.Scanner;

abstract class Products {
    protected String id;
    protected String name;

    public Products(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public abstract String getInventoryInfo();
}

class Foods extends Products {
    private String expiryDate;

    public Foods(String id, String name, String expiryDate) {
        super(id, name);
        this.expiryDate = expiryDate;
    }

    public String getInventoryInfo() {
        return name + " - " + expiryDate;
    }
}

class Electronic extends Products {
    private int warrantyMonths;

    public Electronic(String id, String name, int warrantyMonths) {
        super(id, name);
        this.warrantyMonths = warrantyMonths;
    }

    public String getInventoryInfo() {
        return name + " - " + warrantyMonths + " tháng bảo hành";
    }
}

class Warehouse<T extends Products> {
    private String warehouseName;
    private T[] items;
    private int count;

    public Warehouse(String warehouseName, int capacity) {
        this.warehouseName = warehouseName;
        this.items = (T[]) new Products[capacity];
        this.count = 0;
    }

    public void add(T item) {
        if (count < items.length) {
            items[count++] = item;
        }
    }

    public void printInventory() {
        System.out.println(warehouseName + ":");
        for (int i = 0; i < count; i++) {
            System.out.println(items[i].getInventoryInfo());
        }
    }
}

class Warehouses {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextInt()) {
            sc.close();
            return;
        }

        int n = sc.nextInt();

        Warehouse<Foods> foodWarehouse = new Warehouse<>("Kho Thực phẩm", n);
        Warehouse<Electronic> electronicWarehouse = new Warehouse<>("Kho Điện tử", n);

        for (int i = 0; i < n; i++) {
            String type = sc.next();
            String id = sc.next();
            String name = sc.next();

            if (type.equalsIgnoreCase("F")) {
                String expiryDate = sc.next();
                foodWarehouse.add(new Foods(id, name, expiryDate));
            } else if (type.equalsIgnoreCase("E")) {
                int warrantyMonths = sc.nextInt();
                electronicWarehouse.add(new Electronic(id, name, warrantyMonths));
            }
        }

        foodWarehouse.printInventory();
        System.out.println();
        electronicWarehouse.printInventory();

        sc.close();
    }
}
