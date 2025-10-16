package practice7.TemplateMethod;

public class ExcelReport extends ReportGenerator {
    @Override
    protected void collectData() {
        System.out.println("Сбор данных для Excel отчёта...");
    }

    @Override
    protected void formatData() {
        System.out.println("Форматирование данных для Excel отчёта...");
    }

    @Override
    protected void saveReport() {
        System.out.println("Сохранение Excel отчёта как report.xlsx");
    }

    @Override
    protected boolean customerWantsToSend() {
        return true; // Excel отчёт также отправляется по почте
    }
}
