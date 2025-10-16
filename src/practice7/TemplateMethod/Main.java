package practice7.TemplateMethod;

public class Main {
    public static void main(String[] args) {
        ReportGenerator pdf = new PdfReport();
        ReportGenerator excel = new ExcelReport();
        ReportGenerator html = new HtmlReport();
        ReportGenerator csv = new CsvReport();

        System.out.println("=== Генерация PDF отчёта ===");
        pdf.generateReport();

        System.out.println("=== Генерация Excel отчёта ===");
        excel.generateReport();

        System.out.println("=== Генерация HTML отчёта ===");
        html.generateReport();

        System.out.println("=== Генерация CSV отчёта ===");
        csv.generateReport();
    }
}
