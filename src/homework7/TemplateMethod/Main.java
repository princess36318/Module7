package homework7.TemplateMethod;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Приготовление чая ===");
        Beverage tea = new Tea();
        tea.prepareRecipe();

        System.out.println("\n=== Приготовление кофе (может спросить про добавки) ===");
        Beverage coffee = new Coffee();
        coffee.prepareRecipe();

        System.out.println("\n=== Горячий шоколад (с ингредиентами) ===");
        Beverage hotChoco = new HotChocolate(true, "овсяное молоко");
        hotChoco.prepareRecipe();

        System.out.println("\n=== Горячий шоколад (без какао — демонстрация ошибки) ===");
        Beverage badHotChoco = new HotChocolate(false, "кокосовое молоко");
        badHotChoco.prepareRecipe();

        System.out.println("\nГотово.");
    }
}

