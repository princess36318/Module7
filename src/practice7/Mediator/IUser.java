package practice7.Mediator;

public interface IUser {
    String getName();
    boolean isAdmin();
    void receive(String channel, String fromUser, String message);
    void receiveSystem(String channel, String message);
}
