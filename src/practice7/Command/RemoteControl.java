package practice7.Command;

import java.util.Stack;

public class RemoteControl {
    private ICommand[] onCommands;
    private ICommand[] offCommands;
    private Stack<ICommand> history = new Stack<>();

    public RemoteControl(int slots) {
        onCommands = new ICommand[slots];
        offCommands = new ICommand[slots];
        ICommand noCommand = new NoCommand();

        for (int i = 0; i < slots; i++) {
            onCommands[i] = noCommand;
            offCommands[i] = noCommand;
        }
    }

    public void setCommand(int slot, ICommand onCommand, ICommand offCommand) {
        onCommands[slot] = onCommand;
        offCommands[slot] = offCommand;
    }

    public void pressOnButton(int slot) {
        onCommands[slot].execute();
        history.push(onCommands[slot]);
    }

    public void pressOffButton(int slot) {
        offCommands[slot].execute();
        history.push(offCommands[slot]);
    }

    public void pressUndoButton() {
        if (!history.isEmpty()) {
            ICommand last = history.pop();
            last.undo();
        } else {
            System.out.println("Нет команд для отмены");
        }
    }
}
