package practice7.TemplateMethod;

public class HtmlReport extends ReportGenerator {
    @Override
    protected void collectData() {
        System.out.println("Сбор данных для HTML отчёта...");
    }

    @Override
    protected void formatData() {
        System.out.println("Форматирование данных для HTML отчёта...");
    }

    @Override
    protected void saveReport() {
        System.out.println("Сохранение HTML отчёта как report.html\n");
    }
}
