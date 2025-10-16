package lab7.TemplateMethod;

public class HotChocolate extends Beverage {
    private boolean hasIngredients = true;
    private String milkType = "обычное молоко";

    public HotChocolate(boolean hasIngredients, String milkType) {
        this.hasIngredients = hasIngredients;
        this.milkType = milkType;
    }

    @Override
    protected void brew() {
        if (!hasIngredients) {
            System.out.println("Ошибка: отсутствует какао-порошок! Невозможно приготовить напиток.");
            return;
        }
        System.out.println("Смешивание какао-порошка с водой...");
    }

    @Override
    protected void addCondiments() {
        System.out.println("Добавление " + milkType + " и маршмеллоу...");
    }

    @Override
    protected boolean customerWantsCondiments() {
        return true;
    }
}
