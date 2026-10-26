import java.time.LocalDate;
import java.util.Scanner;

public class Product2 {
    public String name;
    public double basePrice;

    public Product2(String name, double basePrice) {
        this.name = name;
        this.basePrice = basePrice;
    }

    public double getFinalPrice() {
        return basePrice;
    }

    public String getType() {
        return "Product";
    }
}

class Electronics extends Product2 {
    public double wrt;

    public Electronics(String name, double basePrice, double wrt) {
        super(name, basePrice);
        this.wrt = wrt;
    }

    public double getFinalPrice() {
        return basePrice + 0.1 * basePrice + wrt;
    }

    public String getType() {
        return "Electronics";
    }
}

class Food extends Product2 {
    public LocalDate expireDate;

    public Food(String name, double basePrice, String expireDateStr) {
        super(name, basePrice);
        this.expireDate = LocalDate.parse(expireDateStr);
    }

    public double getFinalPrice() {
        LocalDate saleDate = LocalDate.of(2025, 3, 1);
        if (expireDate.isBefore(saleDate.plusDays(7))) {
            return basePrice * 0.8;
        }
        return basePrice;
    }

    public String getType() {
        return "Food";
    }
}

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        sc.nextLine();

        Product2[] order = new Product2[n];
        double total = 0;

        for (int i = 0; i < n; i++) {
            String line = sc.nextLine();
            String[] parts = line.split("\"");

            String type = parts[0].trim();
            String name = parts[1];

            Scanner scRest = new Scanner(parts[2]);

            if (type.equalsIgnoreCase("E")) {
                double basePrice = scRest.nextDouble();
                double wrt = scRest.nextDouble();
                order[i] = new Electronics(name, basePrice, wrt);
            } else if (type.equalsIgnoreCase("F")) {
                double basePrice = scRest.nextDouble();
                String expireDate = scRest.next();
                order[i] = new Food(name, basePrice, expireDate);
            }
            scRest.close();
        }

        for (Product2 p : order) {
            if (p != null) {
                double price = p.getFinalPrice();
                total += price;
                System.out.println(p.name + " - " + p.getType() + " - " + price);
            }
        }

        System.out.println("Total = " + total);
        sc.close();
    }
}
