package homework7.Command;

public class TVOffCommand implements ICommand {
    private TV tv;

    public TVOffCommand(TV tv) {
        this.tv = tv;
    }

    @Override
    public void execute() {
        tv.off();
    }

    @Override
    public void undo() {
        tv.on();
    }

    @Override
    public String getName() {
        return "TVOff";
    }
}
