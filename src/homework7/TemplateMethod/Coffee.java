package homework7.TemplateMethod;
/**
 * Кофе — спрашиваем пользователя, хочет ли он добавки (сахар/молоко).
 * Показывает валидацию ввода через базовый хук customerWantsCondiments().
 */
public class Coffee extends Beverage {

    @Override
    protected void brew() throws Exception {
        System.out.println("Заваривание кофе: помол, заварка...");
        // Можно имитировать ошибку, например, при отсутствии кофе:
        // throw new Exception("Кофе отсутствует!");
    }

    @Override
    protected void addCondiments() {
        System.out.println("Добавление сахара и молока (по желанию)...");
    }

    // Coffee использует стандартный хук customerWantsCondiments(), который спрашивает пользователя
}
