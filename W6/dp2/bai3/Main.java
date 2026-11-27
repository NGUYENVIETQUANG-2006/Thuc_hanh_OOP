class Report {
    private final String title, content;
    Report(String title, String content) { this.title = title; this.content = content; }
    String getTitle() { return title; }
    String getContent() { return content; }
}
interface ReportFormatter { String format(Report data); }
class JsonFormatter implements ReportFormatter {
    public String format(Report r) {
        return "{\"title\":\"" + r.getTitle() + "\",\"content\":\"" + r.getContent() + "\"}";
    }
}
class XmlFormatter implements ReportFormatter {
    public String format(Report r) {
        return "<report><title>" + r.getTitle() + "</title><content>" + r.getContent() + "</content></report>";
    }
}
class ReportService {
    private final ReportFormatter formatter;
    ReportService(ReportFormatter formatter) { this.formatter = formatter; }
    String export(Report data) { return formatter.format(data); }
}

public class Main {
    public static void main(String[] args) {
        Report report = new Report("Doanh thu Q1", "Tăng 15%");
        System.out.println(new ReportService(new JsonFormatter()).export(report));
        System.out.println(new ReportService(new XmlFormatter()).export(report));
    }
}
