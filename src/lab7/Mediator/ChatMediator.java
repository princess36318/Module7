package lab7.Mediator;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ChatMediator implements IMediator {
    private List<Colleague> colleagues;
    private Map<String, List<String>> messageHistory; // история сообщений по пользователям

    public ChatMediator() {
        colleagues = new ArrayList<>();
        messageHistory = new HashMap<>();
    }

    @Override
    public void registerColleague(Colleague colleague) {
        if (!colleagues.contains(colleague)) {
            colleagues.add(colleague);
            messageHistory.put(colleague.getName(), new ArrayList<>());
            System.out.println(colleague.getName() + " присоединился к чату.");
        } else {
            System.out.println(colleague.getName() + " уже зарегистрирован.");
        }
    }

    @Override
    public void removeColleague(Colleague colleague) {
        if (colleagues.remove(colleague)) {
            System.out.println(colleague.getName() + " покинул чат.");
        } else {
            System.out.println("Ошибка: пользователь не найден.");
        }
    }

    @Override
    public void sendMessage(String message, Colleague sender) {
        if (!colleagues.contains(sender)) {
            System.out.println("Ошибка: " + sender.getName() + " не зарегистрирован в чате!");
            return;
        }

        for (Colleague colleague : colleagues) {
            if (colleague != sender) {
                colleague.receiveMessage(sender.getName() + ": " + message);
            }
        }

        logMessage(sender.getName(), "Отправлено всем: " + message);
    }

    @Override
    public void sendPrivateMessage(String message, Colleague sender, Colleague receiver) {
        if (!colleagues.contains(sender) || !colleagues.contains(receiver)) {
            System.out.println("Ошибка: один из пользователей не зарегистрирован в чате!");
            return;
        }

        receiver.receiveMessage("(Приватно от " + sender.getName() + "): " + message);
        logMessage(sender.getName(), "Приватно для " + receiver.getName() + ": " + message);
    }

    private void logMessage(String user, String message) {
        messageHistory.get(user).add(message);
    }

    public void printChatHistory() {
        System.out.println("\n📜 История сообщений:");
        for (Map.Entry<String, List<String>> entry : messageHistory.entrySet()) {
            System.out.println(entry.getKey() + ":");
            for (String msg : entry.getValue()) {
                System.out.println("  - " + msg);
            }
        }
    }
}
