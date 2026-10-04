import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

interface Connectable {
    void connectWifi();
}

public abstract class Device {
    protected String id;
    protected String name;
    protected boolean isOn;

    public Device(String id, String name) {
        this.id = id;
        this.name = name;
        this.isOn = true;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void turnOff() {
        this.isOn = false;
        System.out.println(name + " turned off");
    }

    public void turnOn() {
        this.isOn = true;
        System.out.println(name + " turned on");
    }
}

class SmartLight2 extends Device {
    public SmartLight2(String id, String name) {
        super(id, name);
    }
}

class AirConditioner extends Device implements Connectable {
    public AirConditioner(String id, String name) {
        super(id, name);
    }

    public void connectWifi() {
        System.out.println(name + " connected to wifi");
    }
}

class SmartSpeaker extends Device implements Connectable {
    public SmartSpeaker(String id, String name) {
        super(id, name);
    }

    public void connectWifi() {
        System.out.println(name + " connected to wifi");
    }
}

class Curtain extends Device {
    public Curtain(String id, String name) {
        super(id, name);
    }
}

class SmartHomeHub {
    private List<Device> devices = new ArrayList<>();

    public void addDevice(Device device) {
        devices.add(device);
    }

    public void turnOffAll() {
        System.out.println("Turn Off All Devices:");
        for (Device d : devices) {
            d.turnOff();
        }
    }

    public void setupWifi() {
        System.out.println("Setup Wifi:");
        for (Device d : devices) {
            if (d instanceof Connectable) {
                ((Connectable) d).connectWifi();
            }
        }
    }
}

class Hub {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextInt()) {
            sc.close();
            return;
        }

        int n = sc.nextInt();
        SmartHomeHub hub = new SmartHomeHub();

        for (int i = 0; i < n; i++) {
            String type = sc.next();
            String id = sc.next();
            String name = sc.next();

            switch (type.toUpperCase()) {
                case "L":
                    hub.addDevice(new SmartLight2(id, name));
                    break;
                case "AC":
                    hub.addDevice(new AirConditioner(id, name));
                    break;
                case "S":
                    hub.addDevice(new SmartSpeaker(id, name));
                    break;
                case "C":
                    hub.addDevice(new Curtain(id, name));
                    break;
            }
        }

        hub.turnOffAll();
        System.out.println(); // Dòng trống cách đoạn
        hub.setupWifi();

        sc.close();
    }
}
