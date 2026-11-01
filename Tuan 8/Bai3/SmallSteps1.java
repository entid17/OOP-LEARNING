package Bai3;

abstract class Vehicle {
    protected String plate;
    protected String brand;

    public Vehicle(String plate, String brand) {
        this.plate = plate;
        this.brand = brand;
    }

    protected abstract String getVehicleType();

    public String getInfo() {
        return getVehicleType() + " [" + plate + "] - " + brand;
    }
}

abstract class FuelVehicle extends Vehicle {
    protected double fuelLevel;

    public FuelVehicle(String plate, String brand) {
        super(plate, brand);
    }

    public void refuel(double liters) {
        fuelLevel += liters;
    }
}

class MotorBike extends FuelVehicle {
    public MotorBike(String plate, String brand) {
        super(plate, brand);
    }

    @Override
    protected String getVehicleType() {
        return "Xe máy";
    }
}

class Car extends FuelVehicle {
    public Car(String plate, String brand) {
        super(plate, brand);
    }

    @Override
    protected String getVehicleType() {
        return "Ô tô";
    }
}

class ElectricCar extends Vehicle {
    protected int batteryPercent;

    public ElectricCar(String plate, String brand) {
        super(plate, brand);
    }

    @Override
    protected String getVehicleType() {
        return "Xe điện";
    }

    public void charge(int percent) {
        batteryPercent += percent;
    }
}

public class SmallSteps1 {
    public static void main(String[] args) {
        MotorBike motorBike = new MotorBike("17-B1 12345", "Honda");
        Car car = new Car("30A-12345", "Toyota");
        ElectricCar electricCar =
                new ElectricCar("30E-67890", "VinFast");

        motorBike.refuel(3);
        car.refuel(20);
        electricCar.charge(80);

        Vehicle[] vehicles = {motorBike, car, electricCar};

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getInfo());
        }
    }
}
