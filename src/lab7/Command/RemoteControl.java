package lab7.Command;

 public class RemoteControl {
    private ICommand command;
    private ICommand lastCommand;

    public void setCommand(ICommand command) {
        this.command = command;
    }

    public void pressButton() {
        if (command != null) {
            command.execute();
            lastCommand = command;
        } else {
            System.out.println("Кнопка не назначена!");
        }
    }

    public void pressUndo() {
        if (lastCommand != null) {
            System.out.println("Отмена последней команды:");
            lastCommand.undo();
        } else {
            System.out.println("Нечего отменять!");
        }
    }
}
