class AppConfig {
    private static volatile AppConfig instance;
    private String appName = "MyApp", version = "1.0", logLevel = "INFO";
    private AppConfig() {}
    public static AppConfig getInstance() {
        if (instance == null) {
            synchronized (AppConfig.class) {
                if (instance == null) instance = new AppConfig();
            }
        }
        return instance;
    }
    public String getAppName() { return appName; }
    public String getVersion() { return version; }
    public String getLogLevel() { return logLevel; }
}

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Runnable task = () -> System.out.println(Thread.currentThread().getName()
                + " -> hashCode = " + AppConfig.getInstance().hashCode());
        Thread t1 = new Thread(task, "Thread-1"), t2 = new Thread(task, "Thread-2");
        t1.start(); t2.start(); t1.join(); t2.join();
    }
}
