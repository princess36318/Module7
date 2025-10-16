package practice7.TemplateMethod;

public class PdfReport extends ReportGenerator {
    @Override
    protected void collectData() {
        System.out.println("Сбор данных для PDF отчёта...");
    }

    @Override
    protected void formatData() {
        System.out.println("Форматирование данных для PDF отчёта...");
    }

    @Override
    protected void saveReport() {
        System.out.println("Сохранение PDF отчёта как report.pdf\n");
    }
}
