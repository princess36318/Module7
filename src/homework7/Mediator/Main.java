package homework7.Mediator;

public class Main {
    public static void main(String[] args) {
        ChatRoom chat = new ChatRoom();

        User alice = new User("Алиса");
        User bob = new User("Боб");
        User charlie = new User("Чарли");
        AdminUser admin = new AdminUser("Модератор");

        // Регистрация пользователей
        alice.joinChat(chat);
        bob.joinChat(chat);
        charlie.joinChat(chat);

        // Админ присоединяется
        admin.joinChat(chat);

        System.out.println("\n--- Список пользователей в чате ---");
        System.out.println(chat.listUsers());

        System.out.println("\n--- Сообщения ---");
        alice.send("Всем привет!");
        bob.send("Привет, Алиса!");
        // приватное сообщение
        charlie.sendPrivate("Привет, Боб — это личное.", "Боб");

        System.out.println("\n--- Проверка ошибки: незарегистрированный пользователь пытается отправить ---");
        User outsider = new User("Гость");
        outsider.send("Можно я присоединюсь?"); // должен вывести ошибку, т.к. не зарегистрирован

        System.out.println("\n--- Уведомления админа ---");
        admin.sendSystemNotification("Внимание! Технические работы в 23:00.");

        System.out.println("\n--- Пользователь выходит ---");
        bob.leaveChat();

        System.out.println("\n--- Попытка отправить приватное сообщение вышедшему пользователю ---");
        alice.sendPrivate("Где ты?", "Боб"); // должен показать ошибку: получатель не найден

        System.out.println("\n--- Конец демонстрации ---");
    }
}
