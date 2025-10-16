package lab7.TemplateMethod;

public class Tea extends Beverage {
    @Override
    protected void brew() {
        System.out.println("Заваривание чая...");
    }

    @Override
    protected void addCondiments() {
        System.out.println("Добавление лимона...");
    }

    @Override
    protected boolean customerWantsCondiments() {
        return true; // Всегда добавляем лимон
    }
}
