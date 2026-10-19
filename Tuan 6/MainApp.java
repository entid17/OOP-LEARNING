import java.util.ArrayList;
import java.util.List;

//YC1: Singleton
class Logger {
    private static volatile Logger instance = null;

    private Logger() {}

    public static Logger getInstance() {
        if (instance == null) {
            synchronized (Logger.class) {
                if (instance == null) {
                    instance = new Logger();
                }
            }
        }
        return instance;
    }

    public void log(String message) {
        System.out.println("[LOG]: " + message);
    }
}

//YC2: Factory Method
interface Export {
    void exportData();
}

class PdfExport implements Export {
    public void exportData() {
        System.out.println("Đang xuất dữ liệu ra file PDF...");
    }
}

class ExcelExport implements Export {
    public void exportData() {
        System.out.println("Đang xuất dữ liệu ra file Excel...");
    }
}

abstract class ExportCreator {
    public abstract Export createExport();

    public void doExport() {
        Export exporter = createExport();
        exporter.exportData();
    }
}

class PdfExportCreator extends ExportCreator {
    public Export createExport() {
        return new PdfExport();
    }
}

class ExcelExportCreator extends ExportCreator {
    public Export createExport() {
        return new ExcelExport();
    }
}

//YC3: Adapter
class OldPlayer {
    public void playFile(String name) {
        System.out.println("OldPlayer đang phát tệp: " + name);
    }
}

interface Player {
    void play(String name);
}

class PlayerAdapter implements Player {
    private OldPlayer oldPlayer;

    public PlayerAdapter(OldPlayer oldPlayer) {
        this.oldPlayer = oldPlayer;
    }

    public void play(String name) {
        this.oldPlayer.playFile(name);
    }
}

//YC4: Prototype
class AppConfiguration implements Cloneable {
    private String theme;
    private int maxConnections;
    private List<String> permissions;

    public AppConfiguration(String theme, int maxConnections, List<String> permissions) {
        this.theme = theme;
        this.maxConnections = maxConnections;
        this.permissions = new ArrayList<>(permissions);
    }

    public void setTheme(String theme) {
        this.theme = theme;
    }

    public void addPermission(String perm) {
        this.permissions.add(perm);
    }

    public AppConfiguration clone() {
        try {
            AppConfiguration cloned = (AppConfiguration) super.clone();
            cloned.permissions = new ArrayList<>(this.permissions); // Deep copy danh sách tham chiếu
            return cloned;
        } catch (CloneNotSupportedException e) {
            return new AppConfiguration(this.theme, this.maxConnections, this.permissions);
        }
    }

    public void printConfig(String label) {
        System.out.println(label + " -> Theme: " + theme + ", MaxConn: " + maxConnections + ", Perms: " + permissions);
    }
}

public class MainApp {
    public static void main(String[] args) {
        System.out.println("===== 1. KIỂM TRA SINGLETON (LOGGER) =====");
        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();
        logger1.log("Ghi nhận sự kiện hệ thống.");
        System.out.println("logger1 hashCode: " + logger1.hashCode());
        System.out.println("logger2 hashCode: " + logger2.hashCode());
        System.out.println("Cùng 1 đối tượng duy nhất? " + (logger1 == logger2));

        System.out.println("\n===== 2. KIỂM TRA FACTORY METHOD (EXPORT) =====");
        // main không trực tiếp new PdfExport() hay new ExcelExport()
        ExportCreator pdfCreator = new PdfExportCreator();
        pdfCreator.doExport();

        ExportCreator excelCreator = new ExcelExportCreator();
        excelCreator.doExport();

        System.out.println("\n===== 3. KIỂM TRA ADAPTER (PLAYER) =====");
        OldPlayer legacyPlayer = new OldPlayer();
        Player player = new PlayerAdapter(legacyPlayer);
        player.play("sample_audio.mp3");

        System.out.println("\n===== 4. KIỂM TRA PROTOTYPE (CONFIGURATION) =====");
        List<String> defaultPerms = new ArrayList<>();
        defaultPerms.add("READ");
        defaultPerms.add("WRITE");

        AppConfiguration defaultConfig = new AppConfiguration("Dark", 10, defaultPerms);
        AppConfiguration customConfig = defaultConfig.clone();

        customConfig.setTheme("Light");
        customConfig.addPermission("DELETE");

        defaultConfig.printConfig("Bản gốc (defaultConfig)");
        customConfig.printConfig("Bản sao (customConfig)");
    }
}