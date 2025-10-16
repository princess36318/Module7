package homework7.Command;

public interface ICommand {
    void execute();
    void undo();
    String getName();
}
