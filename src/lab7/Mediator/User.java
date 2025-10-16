package lab7.Mediator;

public class User extends Colleague {

    public User(IMediator mediator, String name) {
        super(mediator, name);
    }

    @Override
    public void send(String message) {
        System.out.println(name + " отправляет сообщение: " + message);
        mediator.sendMessage(message, this);
    }

    public void sendPrivate(String message, Colleague receiver) {
        System.out.println(name + " отправляет приватное сообщение для " + receiver.getName() + ": " + message);
        mediator.sendPrivateMessage(message, this, receiver);
    }

    @Override
    public void receiveMessage(String message) {
        System.out.println(name + " получил сообщение: " + message);
    }
}
