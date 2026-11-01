package Bai5;

abstract class Order {
    private static final double STANDARD_WEIGHT_RATE = 3000;
    private static final double STANDARD_DISTANCE_RATE = 500;

    protected final double weight;
    protected final double distance;

    protected Order(double weight, double distance) {
        this.weight = weight;
        this.distance = distance;
    }

    protected double calculateStandardFee() {
        return weight * STANDARD_WEIGHT_RATE
                + distance * STANDARD_DISTANCE_RATE;
    }

    public abstract double getDeliveryFee();

    public static Order create(
            String type,
            double weight,
            double distance
    ) {
        switch (type) {
            case "STANDARD":
                return new StandardOrder(weight, distance);

            case "EXPRESS":
                return new ExpressOrder(weight, distance);

            case "FRAGILE":
                return new FragileOrder(weight, distance);

            default:
                throw new IllegalArgumentException(
                        "Loại đơn hàng không hợp lệ: " + type
                );
        }
    }
}

class StandardOrder extends Order {
    public StandardOrder(double weight, double distance) {
        super(weight, distance);
    }

    @Override
    public double getDeliveryFee() {
        return calculateStandardFee();
    }
}

class ExpressOrder extends Order {
    private static final double EXPRESS_MULTIPLIER = 1.5;

    public ExpressOrder(double weight, double distance) {
        super(weight, distance);
    }

    @Override
    public double getDeliveryFee() {
        return calculateStandardFee() * EXPRESS_MULTIPLIER;
    }
}

class FragileOrder extends Order {
    private static final double WEIGHT_RATE = 5000;
    private static final double DISTANCE_RATE = 700;
    private static final double HANDLING_FEE = 20000;

    public FragileOrder(double weight, double distance) {
        super(weight, distance);
    }

    @Override
    public double getDeliveryFee() {
        return weight * WEIGHT_RATE
                + distance * DISTANCE_RATE
                + HANDLING_FEE;
    }
}

public class DeliveryCalc {
    public static void main(String[] args) {
        String[] types = {"STANDARD", "EXPRESS", "FRAGILE"};

        double weight = 2;
        double distance = 10;

        for (String type : types) {
            Order order = Order.create(type, weight, distance);

            System.out.println(
                    type + ": " + order.getDeliveryFee()
            );
        }
    }
}
