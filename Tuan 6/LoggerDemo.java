class Loggers {
    //Thuộc tính static lưu thể hiện duy nhất của Logger
    private static Loggers instance = null;

    //Constructor private để ngăn việc gọi 'new Logger()' từ bên ngoài
    private Loggers() {
    }

    //Phương thức static getInstance() trả về đối tượng duy nhất
    public static Loggers getInstance() {
        if (instance == null) {
            instance = new Loggers(); // Khởi tạo lười khi được gọi lần đầu
        }
        return instance;
    }

    // Ghi log mức độ thông tin theo định dạng: [INFO] message
    public void logInfo(String msg) {
        System.out.println("[INFO] " + msg);
    }

    // Ghi log mức độ lỗi theo định dạng: [ERROR] message
    public void logError(String msg) {
        System.out.println("[ERROR] " + msg);
    }
}

public class LoggerDemo {
    public static void main(String[] args) {
        //Gọi Logger.getInstance() ở nhiều nơi
        Loggers logger1 = Loggers.getInstance();
        Loggers logger2 = Loggers.getInstance();

        //Kiểm tra hai biến logger có cùng địa chỉ không (cùng trỏ vào 1 đối tượng)
        System.out.println("Logger instances equal: " + (logger1 == logger2));
        System.out.println();

        //Ghi nhiều log khác nhau qua các thể hiện
        logger1.logInfo("Application started");
        logger1.logInfo("Processing data...");
        logger2.logError("Something went wrong");
    }
}
