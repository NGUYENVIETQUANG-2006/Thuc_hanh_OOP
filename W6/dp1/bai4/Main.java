import java.util.*;

// ===== (a) Adapter =====
interface Sorter { int[] sort(int[] arr); }

class LegacySorter {
    public int[] quickSort(int[] arr) {
        int[] a = arr.clone();
        qs(a, 0, a.length - 1);
        return a;
    }
    private void qs(int[] a, int lo, int hi) {
        if (lo >= hi) return;
        int p = a[(lo + hi) / 2], i = lo, j = hi;
        while (i <= j) {
            while (a[i] < p) i++;
            while (a[j] > p) j--;
            if (i <= j) { int t = a[i]; a[i] = a[j]; a[j] = t; i++; j--; }
        }
        qs(a, lo, j); qs(a, i, hi);
    }
}

class SorterAdapter implements Sorter {
    private final LegacySorter legacy;
    SorterAdapter(LegacySorter legacy) { this.legacy = legacy; }
    public int[] sort(int[] arr) { return legacy.quickSort(arr); }
}

// ===== (b) Prototype =====
class ReportTemplate implements Cloneable {
    private String title, footer;
    private List<String> sections;
    ReportTemplate(String title, String footer, List<String> sections) {
        this.title = title; this.footer = footer; this.sections = new ArrayList<>(sections);
    }
    public void setTitle(String title) { this.title = title; }
    public void addSection(String s) { sections.add(s); }
    @Override public ReportTemplate clone() {
        try {
            ReportTemplate c = (ReportTemplate) super.clone();
            c.sections = new ArrayList<>(this.sections);   // deep copy danh sách
            return c;
        } catch (CloneNotSupportedException e) { throw new AssertionError(e); }
    }
    @Override public String toString() {
        return "Report{title='" + title + "', sections=" + sections + ", footer='" + footer + "'}";
    }
}

public class Main {
    public static void main(String[] args) {
        Sorter sorter = new SorterAdapter(new LegacySorter());
        System.out.println(Arrays.toString(sorter.sort(new int[]{5, 2, 9, 1, 7})));

        ReportTemplate origin = new ReportTemplate("Báo cáo mẫu", "Công ty ABC",
                Arrays.asList("Giới thiệu", "Nội dung"));
        ReportTemplate r1 = origin.clone(); r1.setTitle("Báo cáo Quý 1"); r1.addSection("Phụ lục 1");
        ReportTemplate r2 = origin.clone(); r2.setTitle("Báo cáo Quý 2");
        System.out.println(origin);
        System.out.println(r1);
        System.out.println(r2);
    }
}
