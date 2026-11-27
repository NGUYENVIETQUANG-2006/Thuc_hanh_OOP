import java.util.*;

// 1) Singleton: Logger
class Logger {
    private static Logger instance;
    private Logger() {}
    public static synchronized Logger getInstance() {
        if (instance == null) instance = new Logger();
        return instance;
    }
    public void log(String msg) { System.out.println("[LOG] " + msg); }
}

// 2) Factory Method: Export
interface Export { void export(String data); }
class PdfExport implements Export { public void export(String d) { System.out.println("Xuất PDF: " + d); } }
class ExcelExport implements Export { public void export(String d) { System.out.println("Xuất Excel: " + d); } }
abstract class ExportCreator {
    abstract Export createExport();
    void doExport(String data) { createExport().export(data); }
}
class PdfExportCreator extends ExportCreator { Export createExport() { return new PdfExport(); } }
class ExcelExportCreator extends ExportCreator { Export createExport() { return new ExcelExport(); } }

// 3) Adapter: OldPlayer -> Player
class OldPlayer { void playFile(String name) { System.out.println("OldPlayer playing " + name); } }
interface Player { void play(String name); }
class PlayerAdapter implements Player {
    private final OldPlayer old;
    PlayerAdapter(OldPlayer old) { this.old = old; }
    public void play(String name) { old.playFile(name); }
}

// 4) Prototype: cấu hình
class Config implements Cloneable {
    String name; List<String> options = new ArrayList<>();
    Config(String name) { this.name = name; }
    @Override public Config clone() {
        try {
            Config c = (Config) super.clone();
            c.options = new ArrayList<>(options);
            return c;
        } catch (CloneNotSupportedException e) { throw new AssertionError(e); }
    }
    @Override public String toString() { return name + " " + options; }
}

public class Main {
    public static void main(String[] args) {
        Logger a = Logger.getInstance(), b = Logger.getInstance();
        System.out.println("Logger instances equal: " + (a == b));
        a.log("Bắt đầu");

        ExportCreator[] creators = { new PdfExportCreator(), new ExcelExportCreator() };
        for (ExportCreator c : creators) c.doExport("Báo cáo doanh thu");

        Player p = new PlayerAdapter(new OldPlayer());
        p.play("song.mp3");

        Config origin = new Config("default"); origin.options.add("debug=false");
        Config copy = origin.clone(); copy.name = "custom"; copy.options.add("theme=dark");
        System.out.println("Gốc: " + origin);
        System.out.println("Bản sao: " + copy);
    }
}
