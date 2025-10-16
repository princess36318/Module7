package homework7.TemplateMethod;

import java.util.Scanner;

/**
 * Базовый абстрактный класс с шаблонным методом для приготовления напитка.
 */
public abstract class Beverage {
    private static final Scanner scanner = new Scanner(System.in);

    // Шаблонный метод — финальный, чтобы подклассы не меняли общий алгоритм напрямую
    public final void prepareRecipe() {
        try {
            boilWater();

            if (useAlternativeSequence()) {
                // Подкласс решил изменить порядок шагов — переопределил useAlternativeSequence()
                doAlternativeSequence();
            } else {
                brew();
                pourInCup();

                // Хук — можно пропустить добавки
                if (customerWantsCondiments()) {
                    addCondiments();
                }
            }

            cleanupHook();
        } catch (Exception ex) {
            // Общая обработка ошибок (например, отсутствующие ингредиенты)
            System.out.println("Ошибка при приготовлении напитка: " + ex.getMessage());
        }
    }

    // --- Общие шаги ---
    private void boilWater() {
        System.out.println("Кипячение воды...");
    }

    protected void pourInCup() {
        System.out.println("Наливание в чашку...");
    }

    // --- Шаги, которые реализуют подклассы ---
    protected abstract void brew() throws Exception;
    protected abstract void addCondiments() throws Exception;

    // --- Хуки и расширения ---

    /**
     * Хук: по умолчанию — спрашиваем пользователя, хочет ли он добавки.
     * Есть встроенная валидация: ожидаем Y/N (case-insensitive), в противном случае — повторяем ввод.
     * Подклассы могут переопределить, чтобы не спрашивать пользователя и вернуть true/false.
     */
    protected boolean customerWantsCondiments() {
        while (true) {
            System.out.print("Добавить добавки? (Y/N): ");
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("Y") || input.equalsIgnoreCase("Yes")) {
                return true;
            } else if (input.equalsIgnoreCase("N") || input.equalsIgnoreCase("No")) {
                return false;
            } else {
                System.out.println("Неверный ввод. Введите Y или N.");
            }
        }
    }

    /**
     * Если подкласс возвращает true — используется альтернативная последовательность
     * (подкласс обязан переопределить doAlternativeSequence).
     */
    protected boolean useAlternativeSequence() {
        return false;
    }

    /**
     * Альтернативная последовательность шагов (по умолчанию ничего не делает).
     * Если подкласс возвращает true в useAlternativeSequence(), то следует переопределить и этот метод.
     */
    protected void doAlternativeSequence() throws Exception {
        // default: ничего
        throw new UnsupportedOperationException("Альтернативная последовательность не реализована.");
    }

    /**
     * Хук на завершение — можно переопределить для очистки/логирования.
     */
    protected void cleanupHook() {
        // default: нет действий
    }
}
