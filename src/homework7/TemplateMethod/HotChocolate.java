package homework7.TemplateMethod;
/**
 * Горячий шоколад — имеет уникальную последовательность шагов:
 * сперва смешиваем какао, затем кипятим/подогреваем и только потом добавляем молоко.
 * Здесь демонстрируется пример изменения последовательности — переопределяем useAlternativeSequence()
 * и doAlternativeSequence().
 */
public class HotChocolate extends Beverage {
    private boolean hasCocoa;
    private String milkType;

    public HotChocolate(boolean hasCocoa, String milkType) {
        this.hasCocoa = hasCocoa;
        this.milkType = milkType == null ? "обычное молоко" : milkType;
    }

    @Override
    protected void brew() throws Exception {
        // не используется в основной последовательности, но оставлен для совместимости
        System.out.println("Приготовление основы горячего шоколада...");
    }

    @Override
    protected void addCondiments() throws Exception {
        System.out.println("Добавление " + milkType + " и маршмеллоу...");
    }

    @Override
    protected boolean useAlternativeSequence() {
        return true; // используем свою последовательность
    }

    @Override
    protected void doAlternativeSequence() throws Exception {
        // Обработка ошибки: проверяем наличие какао
        if (!hasCocoa) {
            throw new Exception("Отсутствует какао — нельзя приготовить горячий шоколад.");
        }
        System.out.println("Смешивание какао-порошка с небольшим количеством воды...");
        // затем кипячение/подогрев
        System.out.println("Подогрев смеси...");
        // наливаем
        pourInCup();
        // добавки всегда нужны для горячего шоколада
        addCondiments();
    }

    // чтобы использовать protected pourInCup() из базового класса (он protected),
    // можно либо вызвать напрямую (как выше), либо оставить как есть.
    // Здесь addCondiments/hasCocoa демонстрируют обработку ошибок.
}
