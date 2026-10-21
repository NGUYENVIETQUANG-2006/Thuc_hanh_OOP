package B2;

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

    public String getId() {return id;}
    public String getName() {return name;}

    @Override
    public String toString() {
        return "Khách hàng [" + id + " - " + name + "]";
    }
}

class MessageHistory {
    private Stack<String> messages = new Stack<>();

    public void typeMessage(String text) {
        messages.push(text);
        System.out.println("[Gõ]: \"" + text + "\"");
    }

    public void undo() {
        if (!messages.isEmpty()) {
            String removed = messages.pop();
            System.out.println("[Undo]: Đã xóa câu vừa gõ (\"" + removed + "\")");
        } else {
            System.out.println("[Undo]: Không có tin nhắn nào để Undo.");
        }
    }

    public void viewLast() {
        if (!messages.isEmpty()) {
            System.out.println("[View Last]: \"" + messages.peek() + "\"");
        } else {
            System.out.println("[View Last]: Lịch sử gõ trống.");
        }
    }
}

public class main2 {
    private Queue<Customer> customerQueue = new LinkedList<>();

    public void addCustomer(Customer c) {
        customerQueue.offer(c);
        System.out.println("Khách hàng " + c.getName() + " đã tham gia hàng đợi.");
    }

    public Customer processNextCustomer() {
        if (customerQueue.isEmpty()) {
            System.out.println("Không còn khách đợi.");
            return null;
        }
        Customer current = customerQueue.poll();
        System.out.println("\nĐang xử lý: " + current);
        return current;
    }

    public static void main(String[] args) {
        main2 system = new main2();

        Customer custA = new Customer("C01", "Khách A");
        Customer custB = new Customer("C02", "Khách B");

        system.addCustomer(custA);
        system.addCustomer(custB);

        Customer activeCust = system.processNextCustomer();
        if (activeCust != null) {
            MessageHistory historyA = new MessageHistory();
            historyA.typeMessage("Chào bạn, mình có thể giúp gì?");
            historyA.typeMessage("Đơn hàng của bạn đang được giao.");
            historyA.typeMessage("Dự kiến chiều nay tới.");
            
            historyA.viewLast();
            historyA.undo();
            historyA.viewLast();
        }

        activeCust = system.processNextCustomer();
        if (activeCust != null) {
            MessageHistory historyB = new MessageHistory();
            historyB.typeMessage("Cảm ơn bạn đã liên hệ!");
        }

        system.processNextCustomer();
    }
}
