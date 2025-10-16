package lab7.TemplateMethod;

public class Main {
    public static void main(String[] args) {
        System.out.println("Приготовление чая:");
        Beverage tea = new Tea();
        tea.prepareRecipe();

        System.out.println("\nПриготовление кофе (с добавками):");
        Beverage coffeeWithCondiments = new Coffee(true);
        coffeeWithCondiments.prepareRecipe();

        System.out.println("\nПриготовление кофе (без добавок):");
        Beverage coffeeWithoutCondiments = new Coffee(false);
        coffeeWithoutCondiments.prepareRecipe();

        System.out.println("\nПриготовление горячего шоколада:");
        Beverage hotChocolate = new HotChocolate(true, "овсяное молоко");
        hotChocolate.prepareRecipe();

        System.out.println("\nПриготовление горячего шоколада (без ингредиентов):");
        Beverage hotChocolateNoIngredients = new HotChocolate(false, "кокосовое молоко");
        hotChocolateNoIngredients.prepareRecipe();
    }
}

