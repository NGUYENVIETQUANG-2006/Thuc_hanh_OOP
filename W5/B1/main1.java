public class main1 {
    public static void useString() {
        String h = "";
        long begin = System.currentTimeMillis();
        for (int i = 0; i < 100000; i++) {
            h += "Hello";
        }
        long end = System.currentTimeMillis();
        System.out.println("Thời gian chạy (String): " + (end - begin) + " ms");
    }

    public static void useStringBuffer() {
        StringBuffer str = new StringBuffer();
        long begin = System.currentTimeMillis();
        for (int i = 0; i < 100000; i++) {
            str.append("Hello");
        }
        long end = System.currentTimeMillis();
        System.out.println("Thời gian chạy (StringBuffer): " + (end - begin) + " ms");
    }

    public static void contentAnalysis(String txt) {
        System.out.println("Văn bản gốc: " + txt);

        int sentence = 0;
        for (int i = 0; i < txt.length(); i++) {
            char c = txt.charAt(i);
            if (c == '.' || c == '!' || c == '?') {
                sentence++;
            }
        }
        System.out.println("Số lượng câu: " + sentence);

        StringBuffer str = new StringBuffer(txt);
        String target = "Java";
        String replacement = "Python";
        
        int id = str.indexOf(target);
        while(id != -1) {
            str.replace(id, id + target.length(), replacement);
            id = str.indexOf(target, id + replacement.length());
        }
        System.out.println("Văn bản sau khi thay thế: " + str);
    }

    public static void main(String[] args) {
        useString();
        useStringBuffer();

        String sampleText = "Java là một ngôn ngữ lập trình phổ biến! Bạn có thích Java không? Java giúp xây dựng các ứng dụng lớn.";
        contentAnalysis(sampleText);
    }
}
