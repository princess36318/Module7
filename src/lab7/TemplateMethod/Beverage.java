package lab7.TemplateMethod;

public abstract class Beverage {
    // Шаблонный метод — общий алгоритм
    public final void prepareRecipe() {
        boilWater();
        brew();
        pourInCup();

        if (customerWantsCondiments()) { // «Хук» — можно пропустить добавки
            addCondiments();
        }
    }

    // Общие шаги
    private void boilWater() {
        System.out.println("Кипячение воды...");
    }

    private void pourInCup() {
        System.out.println("Наливание в чашку...");
    }

    // Абстрактные методы (реализуются в подклассах)
    protected abstract void brew();
    protected abstract void addCondiments();

    // Хук — можно переопределить в подклассах
    protected boolean customerWantsCondiments() {
        return true;
    }
}
