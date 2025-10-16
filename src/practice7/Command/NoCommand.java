package practice7.Command;

public class NoCommand implements ICommand {
    public void execute() {
        System.out.println("Команда не назначена");
    }

    public void undo() {
        System.out.println("Отменить нечего");
    }
}
