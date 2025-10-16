package homework7.Mediator;

public interface IMediator {
    void registerUser(User user);
    void unregisterUser(User user);
    void broadcastMessage(String message, User sender);
    void sendPrivateMessage(String message, User sender, String receiverName);
}
