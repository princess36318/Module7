package lab7.Mediator;

public abstract class Colleague {
    protected IMediator mediator;
    protected String name;

    public Colleague(IMediator mediator, String name) {
        this.mediator = mediator;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract void receiveMessage(String message);

    public abstract void send(String message);
}
