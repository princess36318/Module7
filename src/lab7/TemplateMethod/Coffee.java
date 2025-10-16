package lab7.TemplateMethod;

import java.util.Scanner;

public class Coffee extends Beverage {
    private boolean addSugarAndMilk;

    public Coffee(boolean addSugarAndMilk) {
        this.addSugarAndMilk = addSugarAndMilk;
    }

    @Override
    protected void brew() {
        System.out.println("Заваривание кофе...");
    }

    @Override
    protected void addCondiments() {
        System.out.println("Добавление сахара и молока...");
    }

    @Override
    protected boolean customerWantsCondiments() {
        return addSugarAndMilk;
    }
}
