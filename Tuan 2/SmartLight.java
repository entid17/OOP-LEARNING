// File: SmartLight.java

// Lớp phụ: KHÔNG dùng từ khóa public
class CentralHub {
    public void registerDevice(SmartLight light) {
        System.out.println("[HUB] Đang kết nối với thiết bị: " + light.getName());
    }
}

// Lớp chính: trùng tên file, có từ khóa public
public class SmartLight {
    private String id;
    private String name;
    private int brightness;

    public SmartLight(String id, String name, int brightness) {
        this.id = id;
        this.name = name;
        this.brightness = brightness;
    }

    public SmartLight(String id, String name) {
        this(id, name, 50);
    }

    public String getName() {
        return this.name;
    }

    public int getBrightness() {
        return this.brightness;
    }

    public void setBrightness(int brightness) {
        this.brightness = brightness;
        System.out.println("Đèn '" + this.name + "' đã đổi độ sáng thành: " + this.brightness);
    }

    public void setBrightness(String preset) {
        if (preset.equals("MAX")) {
            this.setBrightness(100);
        } else if (preset.equals("MIN")) {
            this.setBrightness(10);
        } else if (preset.equals("ECO")) {
            this.setBrightness(30);
        } else {
            System.out.println("Chế độ không hợp lệ!");
        }
    }

    public void connectToHub(CentralHub hub) {
        hub.registerDevice(this);
    }

    // Hàm main chạy kịch bản kiểm thử
    public static void main(String[] args) {
        CentralHub hub = new CentralHub();

        SmartLight l1 = new SmartLight("L01", "Đèn phòng khách", 80);
        SmartLight l2 = new SmartLight("L02", "Đèn ngủ");

        l2.setBrightness("ECO");

        System.out.println("\n--- BẮT ĐẦU KẾT NỐI HUB ---");
        l1.connectToHub(hub);
        l2.connectToHub(hub);

        System.out.println("\n--- TRẠNG THÁI HIỆN TẠI ---");
        System.out.println(l1.getName() + " - Độ sáng: " + l1.getBrightness());
        System.out.println(l2.getName() + " - Độ sáng: " + l2.getBrightness());
    }
}