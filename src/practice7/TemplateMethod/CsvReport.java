package practice7.TemplateMethod;

public class CsvReport extends ReportGenerator {
    @Override
    protected void collectData() {
        System.out.println("Сбор данных для CSV отчёта...");
    }

    @Override
    protected void formatData() {
        System.out.println("Форматирование данных для CSV отчёта...");
    }

    @Override
    protected void saveReport() {
        System.out.println("Сохранение CSV отчёта как report.csv\n");
    }

    @Override
    protected boolean customerWantsToSend() {
        return true; // CSV отчёт тоже можно отправить
    }
}
