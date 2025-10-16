package homework7.TemplateMethod;

/**
 * Чай — простой напиток. Всегда добавляем лимон (переопределяем хук).
 */
public class Tea extends Beverage {

    @Override
    protected void brew() {
        System.out.println("Заваривание чая: пакетик чая в кружке...");
    }

    @Override
    protected void addCondiments() {
        System.out.println("Добавление лимона...");
    }

    // Для чая не спрашиваем пользователя — всегда добавляем лимон
    @Override
    protected boolean customerWantsCondiments() {
        return true;
    }
}
