public class ReportGenerator {
    private Exporter exporter;
    public ReportGenerator(Exporter exporter) {
        this.exporter = exporter;
    }
    public void generateReport(String data) {
        System.out.println("Generating report...");
        exporter.export(data);
    }

}
