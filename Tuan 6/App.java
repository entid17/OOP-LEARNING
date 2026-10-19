interface Button {
    void render();
}

interface Checkbox {
    void render();
}

class WindowsButton implements Button {
    public void render() {
        System.out.println("Đang vẽ [Button] kiểu giao diện Windows.");
    }
}

class WindowsCheckbox implements Checkbox {
    public void render() {
        System.out.println("Đang vẽ [Checkbox] kiểu giao diện Windows.");
    }
}

class MacButton implements Button {
    public void render() {
        System.out.println("Đang vẽ [Button] kiểu giao diện macOS.");
    }
}

class MacCheckbox implements Checkbox {
    public void render() {
        System.out.println("Đang vẽ [Checkbox] kiểu giao diện macOS.");
    }
}

interface UIFactory {
    Button createButton();
    Checkbox createCheckbox();
}

class WindowsFactory implements UIFactory {
    public Button createButton() {
        return new WindowsButton();
    }

    public Checkbox createCheckbox() {
        return new WindowsCheckbox();
    }
}

class MacFactory implements UIFactory {
    public Button createButton() {
        return new MacButton();
    }

    public Checkbox createCheckbox() {
        return new MacCheckbox();
    }
}

public class App {
    public static void main(String[] args) {
        String osConfig = (args.length > 0) ? args[0] : "win";
        //Nếu lấy luôn String osConfig = args[0] thì mảng args sẽ là mảng rỗng
        //Phải sử dụng điều kiện trên để cho an toàn

        UIFactory factory;
        //Tại 1 biến factory trên Stack chua trỏ vào đâu trên Heap
        //Nếu viết tạo một ô nhớ Win hay Mac trên Heap sẽ vi phạm tính đa hình
        //phải sửa đi sửa lại rất tốn thời gian

        if (osConfig.equalsIgnoreCase("win")) {
            factory = new WindowsFactory();
        } else if (osConfig.equalsIgnoreCase("mac")) {
            factory = new MacFactory();
        } else {
            System.out.println("Cấu hình không hợp lệ: " + osConfig);
            return;
        }

        Button button = factory.createButton();
        Checkbox checkbox = factory.createCheckbox();

        button.render();
        checkbox.render();
    }
}