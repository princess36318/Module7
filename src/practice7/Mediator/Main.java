package practice7.Mediator;

public class Main {
    public static void main(String[] args) {
        ChatMediator mediator = new ChatMediator();

        User admin = new User("Админ", true, mediator);
        User ali = new User("Али", false, mediator);
        User dina = new User("Дина", false, mediator);
        User marat = new User("Марат", false, mediator);

        // Создаём канал и добавляем пользователей
        admin.joinChannel("Общий");
        ali.joinChannel("Общий");
        dina.joinChannel("Общий");

        // Сообщения
        ali.send("Общий", "Привет всем!");
        dina.sendPrivate("Общий", "Али", "Привет, Али!");
        admin.block("Общий", "Али");
        ali.send("Общий", "Вы меня слышите?");

        // Создание нового канала
        marat.joinChannel("Игры");
        admin.joinChannel("Игры");
        marat.send("Игры", "Кто играет сегодня?");
        admin.send("Игры", "Я буду!");

        // Уведомления о выходе
        dina.leaveChannel("Общий");
    }
}
