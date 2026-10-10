import java.util.Date;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

class Customer {
    private String id;
    private String name;

    public Customer(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String toString() {
        return "Customer[id=" + id + ", name=" + name + "]";
    }
}

class Message {
    private String id;
    private String content;

    public Message(String id, String content) {
        this.id = id;
        this.content = content;
    }

    public String getId() {
        return id;
    }

    public String getContent() {
        return content;
    }

    public String toString() {
        return "[" + id + "] " + content;
    }
}

class Ticket {
    private String id;
    private String content;
    private Date timestamp;

    public Ticket(String id, String content, Date timestamp) {
        this.id = id;
        this.content = content;
        this.timestamp = timestamp;
    }

    public String getId() {
        return id;
    }

    public String getContent() {
        return content;
    }

    public Date getTimestamp() {
        return timestamp;
    }

    public String toString() {
        return "Ticket[id=" + id + ", time=" + timestamp + ", issue=" + content + "]";
    }
}

class CustomerQueue {
    private Queue<Customer> queue = new LinkedList<>();

    public void addCustomer(Customer customer) {
        queue.offer(customer);
        System.out.println("-> Đã xếp " + customer.getName() + " vào hàng đợi.");
    }

    public Customer serveCustomer() {
        Customer nextCustomer = queue.poll();
        if (nextCustomer == null) {
            System.out.println("Thông báo: Không còn khách đợi.");
            return null;
        }
        System.out.println("\n*** Bắt đầu xử lý: " + nextCustomer.getName() + " (ID: " + nextCustomer.getId() + ") ***");
        return nextCustomer;
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }
}

class MessageHistory {
    private Stack<Message> history = new Stack<>();

    public void pushMessage(Message message) {
        history.push(message);
        System.out.println("Gửi tin: " + message.getContent());
    }

    public Message undo() {
        if (history.isEmpty()) {
            System.out.println("Không có tin nhắn nào để hoàn tác.");
            return null;
        }
        Message removed = history.pop();
        System.out.println("<- [Undo] Đã xóa tin nhắn vừa gõ: \"" + removed.getContent() + "\"");
        return removed;
    }

    public Message viewLast() {
        if (history.isEmpty()) {
            System.out.println("Hộp thoại chưa có tin nhắn nào.");
            return null;
        }
        Message lastMessage = history.peek();
        System.out.println("[View Last]: " + lastMessage.getContent());
        return lastMessage;
    }

    public void clear() {
        history.clear();
    }
}

public class SupportSystemDemo {
    public static void main(String[] args) {
        CustomerQueue customerQueue = new CustomerQueue();
        MessageHistory chatHistory = new MessageHistory();

        System.out.println("--- 1. TIẾP NHẬN YÊU CẦU ---");
        Customer customerA = new Customer("C01", "Khách A");
        Customer customerB = new Customer("C02", "Khách B");

        customerQueue.addCustomer(customerA);
        customerQueue.addCustomer(customerB);

        customerQueue.serveCustomer();
        chatHistory.pushMessage(new Message("M1", "Chào bạn, mình có thể giúp gì cho bạn?"));
        chatHistory.pushMessage(new Message("M2", "Đơn hàng của bạn đã bị hủy do hết hàng."));
        chatHistory.pushMessage(new Message("M3", "Vui lòng cho mình xin mã đơn hàng nhé!"));

        chatHistory.viewLast();

        chatHistory.undo();

        chatHistory.clear();

        customerQueue.serveCustomer();
        chatHistory.pushMessage(new Message("M4", "Chào bạn, mình hỗ trợ kiểm tra trạng thái đơn giúp bạn nhé!"));

        customerQueue.serveCustomer();
    }
}