package practice7.Mediator;

public class User implements IUser {
    private final String name;
    private final boolean admin;
    private final IMediator mediator;

    public User(String name, boolean admin, IMediator mediator) {
        this.name = name;
        this.admin = admin;
        this.mediator = mediator;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public boolean isAdmin() {
        return admin;
    }

    @Override
    public void receive(String channel, String fromUser, String message) {
        System.out.println("[" + channel + "] " + fromUser + ": " + message + " -> " + name);
    }

    @Override
    public void receiveSystem(String channel, String message) {
        System.out.println("[" + channel + "][СИСТЕМА]: " + message + " -> " + name);
    }

    // Методы для взаимодействия с посредником
    public void joinChannel(String channel) {
        mediator.addUser(channel, this);
    }

    public void leaveChannel(String channel) {
        mediator.removeUser(channel, this);
    }

    public void send(String channel, String message) {
        mediator.sendMessage(channel, this, message);
    }

    public void sendPrivate(String channel, String recipient, String message) {
        mediator.sendPrivate(channel, this, recipient, message);
    }

    public void block(String channel, String userName) {
        mediator.blockUser(channel, this, userName);
    }
}
