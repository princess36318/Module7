package homework7.Mediator;

public class User {
    private String name;
    private IMediator mediator;

    public User(String name) {
        this.name = name;
    }

    // используется посредником при регистрации/удалении
    public void setMediator(IMediator mediator) {
        this.mediator = mediator;
    }

    public String getName() {
        return name;
    }

    // Отправить сообщение всем (через посредника)
    public void send(String message) {
        if (mediator == null) {
            System.out.println("Ошибка: " + name + " не подключён(а) к чату. Невозможно отправить сообщение.");
            return;
        }
        System.out.println(name + " отправляет (всем): " + message);
        mediator.broadcastMessage(message, this);
    }

    // Отправить приватное сообщение
    public void sendPrivate(String message, String receiverName) {
        if (mediator == null) {
            System.out.println("Ошибка: " + name + " не подключён(а) к чату. Невозможно отправить приватное сообщение.");
            return;
        }
        System.out.println(name + " отправляет (лично -> " + receiverName + "): " + message);
        mediator.sendPrivateMessage(message, this, receiverName);
    }

    // Получить сообщение (вызывается посредником)
    public void receiveMessage(String message) {
        System.out.println("[" + name + " получил(а)]: " + message);
    }

    // Присоединиться к чату
    public void joinChat(IMediator chat) {
        if (chat == null) {
            System.out.println("Ошибка: чат не задан.");
            return;
        }
        chat.registerUser(this);
    }

    // Покинуть чат
    public void leaveChat() {
        if (mediator == null) {
            System.out.println("Ошибка: " + name + " не в чате.");
            return;
        }
        mediator.unregisterUser(this);
    }
}
