public class AppConfig {
    private static volatile AppConfig instance = null;

    // cho = null: khởi tạo lười - đối tượng chưa được tạo sẵn, chỉ khi nào cần mới tạo
    //<chưa trỏ tới bất kì cái gì trên Heap nên coi như chưa dùng>
    // volatile: Giúp giữ nguyên tuần tự các bước ở lệnh new: cấp phát ô nhớ -> gọi constructor -> gán địa chỉ
    //<chống đảo lệnh>

    private String appName;
    private String version;
    private String logLevel;

    private AppConfig() {
        this.appName = "UET Application";
        this.version = "1.0.0";
        this.logLevel = "INFO";
    }
    // AN TOÀN ĐA LUỒNG: Check luồng 2 lần
    public static AppConfig getInstance() {
        if (instance == null) {
            synchronized (AppConfig.class) { //synchronized chỉ cho phép các luồng đi vào lần lượt
                if (instance == null) {
                    instance = new AppConfig();
                }
            }
        }
        return instance;
    }

    public String getAppName() {
        return appName;
    }

    public void setAppName(String appName) {
        this.appName = appName;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public String getLogLevel() {
        return logLevel;
    }

    public void setLogLevel(String logLevel) {
        this.logLevel = logLevel;
    }

    public static void main(String[] args) {
        //Tạo luồng 1
        Thread t1 = new Thread(() -> {
            AppConfig config1 = AppConfig.getInstance();
            System.out.println("Thread 1 - HashCode: " + config1.hashCode());
        });

        //Tạo luồng 2
        Thread t2 = new Thread(() -> {
            AppConfig config2 = AppConfig.getInstance();
            System.out.println("Thread 2 - HashCode: " + config2.hashCode());
        });

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

