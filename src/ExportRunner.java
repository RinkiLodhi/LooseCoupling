public class ExportRunner {
    public static void main(String[] args) {
        // PDF export strategy
        ReportGenerator pdfReport = new ReportGenerator(new PdfExporter());
        pdfReport.generateReport("Sales Data Q1");

        // CSV export strategy
        ReportGenerator csvReport = new ReportGenerator(new CsvExporter());
        csvReport.generateReport("Sales Data Q1");
    }
}
