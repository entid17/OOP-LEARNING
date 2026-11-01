package Bai4;

import java.util.ArrayList;
import java.util.List;

abstract class Vehicle {
    private final String plate;

    protected Vehicle(String plate) {
        this.plate = plate;
    }

    public String getPlate() {
        return plate;
    }

    public abstract double getFee(int hours);

    public abstract int getBonusPoints(int hours);
}

class Car extends Vehicle {
    private static final double BASE_FEE = 10;
    private static final int INCLUDED_HOURS = 2;
    private static final double EXTRA_HOURLY_FEE = 3;
    private static final int BONUS_POINTS = 1;

    public Car(String plate) {
        super(plate);
    }

    @Override
    public double getFee(int hours) {
        double fee = BASE_FEE;

        if (hours > INCLUDED_HOURS) {
            fee += (hours - INCLUDED_HOURS) * EXTRA_HOURLY_FEE;
        }

        return fee;
    }

    @Override
    public int getBonusPoints(int hours) {
        return BONUS_POINTS;
    }
}

class Bike extends Vehicle {
    private static final double BASE_FEE = 5;
    private static final int INCLUDED_HOURS = 3;
    private static final double EXTRA_HOURLY_FEE = 2;
    private static final int BONUS_POINTS = 1;

    public Bike(String plate) {
        super(plate);
    }

    @Override
    public double getFee(int hours) {
        double fee = BASE_FEE;

        if (hours > INCLUDED_HOURS) {
            fee += (hours - INCLUDED_HOURS) * EXTRA_HOURLY_FEE;
        }

        return fee;
    }

    @Override
    public int getBonusPoints(int hours) {
        return BONUS_POINTS;
    }
}

class Truck extends Vehicle {
    private static final int BASE_FEE = 15;
    private static final int HOURLY_FEE = 4;

    private static final int BASE_BONUS_POINTS = 1;
    private static final int EXTRA_BONUS_POINTS = 1;
    private static final int BONUS_HOURS_THRESHOLD = 5;

    public Truck(String plate) {
        super(plate);
    }

    @Override
    public double getFee(int hours) {
        return BASE_FEE + hours * HOURLY_FEE;
    }

    @Override
    public int getBonusPoints(int hours) {
        if (hours > BONUS_HOURS_THRESHOLD) {
            return BASE_BONUS_POINTS + EXTRA_BONUS_POINTS;
        }

        return BASE_BONUS_POINTS;
    }
}

class ParkingTicket {
    private final Vehicle vehicle;
    private final int hours;

    public ParkingTicket(Vehicle vehicle, int hours) {
        this.vehicle = vehicle;
        this.hours = hours;
    }

    public double getFee() {
        return vehicle.getFee(hours);
    }

    public int getBonusPoints() {
        return vehicle.getBonusPoints(hours);
    }

    public String getReceiptLine() {
        return "\t" + vehicle.getPlate() + "\t" + getFee() + "\n";
    }
}

class ParkingCustomer {
    private final String name;
    private final List<ParkingTicket> tickets = new ArrayList<>();

    public ParkingCustomer(String name) {
        this.name = name;
    }

    public void addTicket(ParkingTicket ticket) {
        tickets.add(ticket);
    }

    public double getTotalFee() {
        double totalFee = 0;

        for (ParkingTicket ticket : tickets) {
            totalFee += ticket.getFee();
        }

        return totalFee;
    }

    public int getTotalBonusPoints() {
        int bonusPoints = 0;

        for (ParkingTicket ticket : tickets) {
            bonusPoints += ticket.getBonusPoints();
        }

        return bonusPoints;
    }

    public String receipt() {
        StringBuilder result = new StringBuilder();

        result.append("Parking Receipt for ").append(name).append("\n");

        for (ParkingTicket ticket : tickets) {
            result.append(ticket.getReceiptLine());
        }

        result.append("Total fee is ").append(getTotalFee()).append("\n");
        result.append("You earned ")
                .append(getTotalBonusPoints())
                .append(" bonus points");

        return result.toString();
    }
}

class OriginalParkingCustomer {
    static final int CAR = 0;
    static final int BIKE = 1;
    static final int TRUCK = 2;

    private final String name;
    private final List<OriginalTicket> tickets = new ArrayList<>();

    private static class OriginalTicket {
        private final String plate;
        private final int type;
        private final int hours;

        private OriginalTicket(String plate, int type, int hours) {
            this.plate = plate;
            this.type = type;
            this.hours = hours;
        }
    }

    public OriginalParkingCustomer(String name) {
        this.name = name;
    }

    public void addTicket(String plate, int type, int hours) {
        tickets.add(new OriginalTicket(plate, type, hours));
    }

    public String receipt() {
        double totalFee = 0;
        int bonusPoints = 0;
        String result = "Parking Receipt for " + name + "\n";

        for (OriginalTicket each : tickets) {
            double thisFee = 0;

            switch (each.type) {
                case CAR:
                    thisFee += 10;
                    if (each.hours > 2) {
                        thisFee += (each.hours - 2) * 3;
                    }
                    break;

                case BIKE:
                    thisFee += 5;
                    if (each.hours > 3) {
                        thisFee += (each.hours - 3) * 2;
                    }
                    break;

                case TRUCK:
                    thisFee += 15 + each.hours * 4;
                    break;
            }

            totalFee += thisFee;

            bonusPoints++;

            if (each.type == TRUCK && each.hours > 5) {
                bonusPoints++;
            }

            result += "\t" + each.plate + "\t" + thisFee + "\n";
        }

        result += "Total fee is " + totalFee + "\n";
        result += "You earned " + bonusPoints + " bonus points";

        return result;
    }
}

public class SmallSteps2 {
    public static void main(String[] args) {
        OriginalParkingCustomer before =
                new OriginalParkingCustomer("An");

        before.addTicket("30A-12345", OriginalParkingCustomer.CAR, 4);
        before.addTicket("17-B1-67890", OriginalParkingCustomer.BIKE, 5);
        before.addTicket("29C-99999", OriginalParkingCustomer.TRUCK, 6);

        ParkingCustomer after = new ParkingCustomer("An");

        after.addTicket(new ParkingTicket(new Car("30A-12345"), 4));
        after.addTicket(new ParkingTicket(new Bike("17-B1-67890"), 5));
        after.addTicket(new ParkingTicket(new Truck("29C-99999"), 6));

        String beforeReceipt = before.receipt();
        String afterReceipt = after.receipt();

        System.out.println("=== TRƯỚC REFACTOR ===");
        System.out.println(beforeReceipt);

        System.out.println("\n=== SAU REFACTOR ===");
        System.out.println(afterReceipt);

        System.out.println(
                "\nOutput giống nhau: " + beforeReceipt.equals(afterReceipt)
        );
    }
}