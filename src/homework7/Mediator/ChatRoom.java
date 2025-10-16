package homework7.Mediator;

import java.util.*;

public class ChatRoom implements IMediator {
    private final Map<String, User> users = new LinkedHashMap<>(); // сохраняем порядок подключения
    private final List<String> notifications = new ArrayList<>(); // опционально: хранение уведомлений

    @Override
    public synchronized void registerUser(User user) {
        if (user == null || user.getName() == null || user.getName().isEmpty()) {
            System.out.println("Ошибка: некорректный пользователь.");
            return;
        }
        if (users.containsKey(user.getName())) {
            System.out.println("Пользователь с именем '" + user.getName() + "' уже в чате.");
            return;
        }
        users.put(user.getName(), user);
        user.setMediator(this);
        String note = "Уведомление: " + user.getName() + " присоединился(ась) к чату.";
        notifications.add(note);
        System.out.println(note);
        // оповестить всех, кроме присоединившегося
        broadcastMessage("Привет, " + user.getName() + " присоединился(ась) к чату!", user);
    }

    @Override
    public synchronized void unregisterUser(User user) {
        if (user == null || !users.containsKey(user.getName())) {
            System.out.println("Ошибка: пользователь не найден в чате.");
            return;
        }
        users.remove(user.getName());
        String note = "Уведомление: " + user.getName() + " покинул(а) чат.";
        notifications.add(note);
        System.out.println(note);
        broadcastMessage(user.getName() + " покинул(а) чат.", user);
        user.setMediator(null);
    }

    @Override
    public synchronized void broadcastMessage(String message, User sender) {
        if (sender == null || !users.containsKey(sender.getName())) {
            System.out.println("Ошибка: отправитель не зарегистрирован в чате.");
            return;
        }
        for (User u : users.values()) {
            if (!u.getName().equals(sender.getName())) {
                u.receiveMessage(sender.getName() + " (всем): " + message);
            }
        }
    }

    @Override
    public synchronized void sendPrivateMessage(String message, User sender, String receiverName) {
        if (sender == null || !users.containsKey(sender.getName())) {
            System.out.println("Ошибка: отправитель не зарегистрирован в чате.");
            return;
        }
        User receiver = users.get(receiverName);
        if (receiver == null) {
            System.out.println("Ошибка: получатель '" + receiverName + "' не найден в чате.");
            return;
        }
        receiver.receiveMessage(sender.getName() + " (лично): " + message);
        // можно логировать приватные сообщения, если нужно
    }

    // Утилиты
    public synchronized List<String> getNotifications() {
        return new ArrayList<>(notifications);
    }

    public synchronized List<String> listUsers() {
        return new ArrayList<>(users.keySet());
    }
}
