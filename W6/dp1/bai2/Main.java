interface Notification { void send(String msg); }
class EmailNotification implements Notification {
    public void send(String msg) { System.out.println("[Email] " + msg); }
}
class SmsNotification implements Notification {
    public void send(String msg) { System.out.println("[SMS] " + msg); }
}
abstract class NotificationApp {
    public void notifyUser(String msg) { createNotification().send(msg); }
    protected abstract Notification createNotification();   // factory method
}
class EmailApp extends NotificationApp {
    protected Notification createNotification() { return new EmailNotification(); }
}
class SmsApp extends NotificationApp {
    protected Notification createNotification() { return new SmsNotification(); }
}

public class Main {
    public static void main(String[] args) {
        NotificationApp app = new EmailApp();   // đổi thành new SmsApp() để đổi kênh
        app.notifyUser("Xin chào!");
        new SmsApp().notifyUser("Mã OTP: 123456");
    }
}
