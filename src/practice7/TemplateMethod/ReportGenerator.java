package practice7.TemplateMethod;

public abstract class ReportGenerator {
    // Шаблонный метод (общий алгоритм, нельзя переопределить)
    public final void generateReport() {
        collectData();
        formatData();
        saveReport();
        if (customerWantsToSend()) {
            sendByEmail();
        }
    }

    // Абстрактные методы (обязательны для реализации)
    protected abstract void collectData();
    protected abstract void formatData();
    protected abstract void saveReport();

    // Hook — можно переопределить при необходимости
    protected boolean customerWantsToSend() {
        return false;
    }

    protected void sendByEmail() {
        System.out.println("Отчёт отправлен по электронной почте.\n");
    }
}

