package practice7.Command;

public class TVOffCommand implements ICommand {
    private Television tv;

    public TVOffCommand(Television tv) {
        this.tv = tv;
    }

    public void execute() {
        tv.off();
    }

    public void undo() {
        tv.on();
    }
}
