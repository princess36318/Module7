package lab7.Command;

public class TVOnCommand implements ICommand {
    private Television tv;
    public TVOnCommand(Television tv) { this.tv = tv; }
    public void execute() { tv.on(); }
    public void undo() { tv.off(); }
}