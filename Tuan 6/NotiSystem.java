interface Notifier {
    void send(String msg);
}

class EmailNotifier implements Notifier {
    public void send(String msg) {
        System.out.println("[Email] Gửi thông báo: " + msg);
    }
}

abstract class NotifierDecorator implements Notifier {
    protected Notifier wrappee;

    public NotifierDecorator(Notifier notifier) {
        this.wrappee = notifier;
    }

    public void send(String msg) {
        this.wrappee.send(msg);
    }
}

class SMSNotifier extends NotifierDecorator {
    public SMSNotifier(Notifier notifier) {
        super(notifier);
    }

    public void send(String msg) {
        super.send(msg); // Chạy các kênh trước đó
        System.out.println("[SMS] Gửi thông báo: " + msg); // Bổ sung kênh SMS
    }
}

class FacebookNotifier extends NotifierDecorator {
    public FacebookNotifier(Notifier notifier) {
        super(notifier);
    }

    public void send(String msg) {
        super.send(msg); // Chạy các kênh trước đó
        System.out.println("[Facebook] Gửi thông báo: " + msg); // Bổ sung kênh Facebook
    }
}

public class NotiSystem {
    public static void main(String[] args) {
        Notifier notifier = new EmailNotifier();

        notifier = new FacebookNotifier(notifier);

        notifier = new SMSNotifier(notifier);

        String message = "Điểm thi kết thúc học phần đã được cập nhật!";

        System.out.println("--- BẮT ĐẦU GỬI THÔNG BÁO ĐA KÊNH ---");
        notifier.send(message);
    }
}