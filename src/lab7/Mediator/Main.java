package lab7.Mediator;

public class Main {
    public static void main(String[] args) {
        // Создаём общий менеджер чатов
        GroupChatMediator groupManager = new GroupChatMediator();

        // Создаём группы
        groupManager.createGroup("Основной чат");
        groupManager.createGroup("Рабочая группа");

        // Получаем посредников для групп
        ChatMediator mainChat = groupManager.getGroup("Основной чат");
        ChatMediator workChat = groupManager.getGroup("Рабочая группа");

        // Создаём участников
        User alice = new User(mainChat, "Алиса");
        User bob = new User(mainChat, "Боб");
        User charlie = new User(mainChat, "Чарли");
        User diana = new User(workChat, "Диана");

        // Регистрируем участников в их чатах
        mainChat.registerColleague(alice);
        mainChat.registerColleague(bob);
        mainChat.registerColleague(charlie);

        workChat.registerColleague(diana);

        // Общение в основном чате
        alice.send("Привет всем!");
        bob.send("Привет, Алиса!");
        charlie.sendPrivate("Как дела, Боб?", bob);

        // Участник, не зарегистрированный в чате
        User outsider = new User(mainChat, "Гость");
        outsider.send("Можно войти в чат?"); // выдаст ошибку

        // Диана пишет в рабочей группе
        diana.send("Привет, команда!");

        // Просмотр истории сообщений
        mainChat.printChatHistory();
    }
}
