interface Button { void render(); }
interface Checkbox { void render(); }
interface UIFactory { Button createButton(); Checkbox createCheckbox(); }

class WindowsButton implements Button { public void render() { System.out.println("Render Windows Button"); } }
class WindowsCheckbox implements Checkbox { public void render() { System.out.println("Render Windows Checkbox"); } }
class MacButton implements Button { public void render() { System.out.println("Render Mac Button"); } }
class MacCheckbox implements Checkbox { public void render() { System.out.println("Render Mac Checkbox"); } }

class WindowsFactory implements UIFactory {
    public Button createButton() { return new WindowsButton(); }
    public Checkbox createCheckbox() { return new WindowsCheckbox(); }
}
class MacFactory implements UIFactory {
    public Button createButton() { return new MacButton(); }
    public Checkbox createCheckbox() { return new MacCheckbox(); }
}

public class Main {
    public static void main(String[] args) {
        String config = args.length > 0 ? args[0] : "win";
        UIFactory factory;
        if (config.equalsIgnoreCase("mac")) factory = new MacFactory();
        else if (config.equalsIgnoreCase("win")) factory = new WindowsFactory();
        else throw new IllegalArgumentException("Cấu hình không hợp lệ: " + config);
        factory.createButton().render();
        factory.createCheckbox().render();
    }
}
