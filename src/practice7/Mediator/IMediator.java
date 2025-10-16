package practice7.Mediator;

public interface IMediator {
    void sendMessage(String channel, IUser sender, String message);
    void sendPrivate(String channel, IUser sender, String recipientName, String message);
    void addUser(String channel, IUser user);
    void removeUser(String channel, IUser user);
    void blockUser(String channel, IUser admin, String userName);
}
