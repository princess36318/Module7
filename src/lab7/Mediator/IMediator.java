package lab7.Mediator;

public interface IMediator {
    void sendMessage(String message, Colleague sender);
    void sendPrivateMessage(String message, Colleague sender, Colleague receiver);
    void registerColleague(Colleague colleague);
    void removeColleague(Colleague colleague);
}
