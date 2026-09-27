import java.util.Scanner;

public class Room {
    public double basePrice;
    public int days;

    public Room(int days, double basePrice) {
        this.basePrice = basePrice;
        this.days = days;
    }

    public double getPrice() {return basePrice;}

    public String getType() {return "Room";}

}

class Standard extends Room {

    public Standard(double baseprice, int days) {
        super(days, baseprice);
    }

    public double getPrice() {
        if (days > 3) { return basePrice * days * 0.95;}
        return basePrice * days;
    }
}

class VIP extends Room {

    public VIP(double baseprice, int days) {
        super(days, baseprice);
    }

    public double getPrice() {
        return basePrice * days;
    }
}

class Total {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String type = sc.next();

        int days = sc.nextInt();

        Room r = null;

        if (type.equalsIgnoreCase("S")) {
            r = new Standard(500000, days);
        } else if (type.equalsIgnoreCase("V")) {
            r = new VIP(2000000, days);
        }

        if (r != null) {
            System.out.println("So tien phai tra: " + r.getPrice());
        }

        sc.close();
    }
}

