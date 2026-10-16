interface Notification {
    void send(String msg);
}

class EmailNotification implements Notification {
    public void send(String msg) {
        System.out.println("[Email] Gửi nội dung: " + msg);
    }
}

class SmsNotification implements Notification {
    public void send(String msg) {
        System.out.println("[SMS] Gửi nội dung: " + msg);
    }
}

abstract class NotificationApp {
    public abstract Notification createNotification();

    public void notifyUser(String msg) {
        Notification notification = createNotification();
        notification.send(msg);
    }
}

class EmailApp extends NotificationApp {
    public Notification createNotification() {
        return new EmailNotification();
    }
}

class SmsApp extends NotificationApp {
    public Notification createNotification() {
        return new SmsNotification();
    }
}

public class NotificationSystem {
    public static void main(String[] args) {
        NotificationApp emailApp = new EmailApp();
        emailApp.notifyUser("Học phí kỳ này đã được cập nhật!");

        NotificationApp smsApp = new SmsApp();
        smsApp.notifyUser("Mã OTP của bạn là: 123456");
    }
}
