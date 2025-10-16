package practice7.Command;

public class TVOnCommand implements ICommand {
    private Television tv;

    public TVOnCommand(Television tv) {
        this.tv = tv;
    }

    public void execute() {
        tv.on();
        tv.setChannel(1);
    }

    public void undo() {
        tv.off();
    }
}
