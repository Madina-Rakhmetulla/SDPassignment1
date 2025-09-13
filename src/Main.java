public class Main {
    public static void main(String[] args) {
        Report report = new Report.Builder()
                .setTitle("Software Design Patterns")
                .setAuthor("Madina")
                .setDate("12-09-2025")
                .setContent("This report explains the Builder Pattern ...")
                .build();
        System.out.println(report);
    }
}