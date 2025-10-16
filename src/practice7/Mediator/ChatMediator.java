package practice7.Mediator;

import java.util.*;

public class ChatMediator implements IMediator {
    // Канал -> список пользователей
    private final Map<String, List<IUser>> channels = new HashMap<>();
    // Заблокированные пользователи по каналу
    private final Map<String, Set<String>> blocked = new HashMap<>();

    @Override
    public void sendMessage(String channel, IUser sender, String message) {
        if (!channels.containsKey(channel)) {
            System.out.println("[Ошибка] Канал '" + channel + "' не существует.");
            return;
        }
        if (isBlocked(channel, sender.getName())) {
            System.out.println("[Ошибка] " + sender.getName() + " заблокирован в канале " + channel);
            return;
        }
        for (IUser u : channels.get(channel)) {
            if (!u.getName().equals(sender.getName())) {
                u.receive(channel, sender.getName(), message);
            }
        }
    }

    @Override
    public void sendPrivate(String channel, IUser sender, String recipientName, String message) {
        if (!channels.containsKey(channel)) {
            System.out.println("[Ошибка] Канал '" + channel + "' не существует.");
            return;
        }
        IUser recipient = channels.get(channel).stream()
                .filter(u -> u.getName().equals(recipientName))
                .findFirst().orElse(null);

        if (recipient == null) {
            System.out.println("[Ошибка] Получатель " + recipientName + " не найден в канале " + channel);
            return;
        }
        recipient.receive(channel, sender.getName() + " (лично)", message);
    }

    @Override
    public void addUser(String channel, IUser user) {
        channels.computeIfAbsent(channel, c -> new ArrayList<>()).add(user);
        System.out.println(user.getName() + " вошёл в канал " + channel);
        notifyAllUsers(channel, user.getName() + " присоединился к чату!");
    }

    @Override
    public void removeUser(String channel, IUser user) {
        List<IUser> users = channels.get(channel);
        if (users != null) {
            users.remove(user);
            notifyAllUsers(channel, user.getName() + " покинул чат.");
        }
    }

    @Override
    public void blockUser(String channel, IUser admin, String userName) {
        if (!admin.isAdmin()) {
            System.out.println("[Ошибка] Только администратор может блокировать.");
            return;
        }
        blocked.computeIfAbsent(channel, c -> new HashSet<>()).add(userName);
        notifyAllUsers(channel, "Админ " + admin.getName() + " заблокировал пользователя " + userName);
    }

    private boolean isBlocked(String channel, String name) {
        return blocked.containsKey(channel) && blocked.get(channel).contains(name);
    }

    private void notifyAllUsers(String channel, String message) {
        List<IUser> users = channels.get(channel);
        if (users != null) {
            for (IUser u : users) {
                u.receiveSystem(channel, message);
            }
        }
    }
}
