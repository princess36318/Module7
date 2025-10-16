package homework7.Command;

import java.util.Deque;
import java.util.LinkedList;

public class Invoker {
    // История выполненных команд (LIFO) — можно хранить N последних
    private Deque<ICommand> history;
    private int historyLimit;

    public Invoker(int historyLimit) {
        this.historyLimit = historyLimit;
        this.history = new LinkedList<>();
    }

    public void executeCommand(ICommand command) {
        try {
            command.execute();
            pushToHistory(command);
            log("Executed: " + command.getName());
        } catch (Exception ex) {
            System.out.println("Ошибка при выполнении команды " + command.getName() + ": " + ex.getMessage());
        }
    }

    private void pushToHistory(ICommand cmd) {
        history.push(cmd);
        // ограничение размера истории
        while (history.size() > historyLimit) {
            history.removeLast();
        }
    }

    public void undoLast() {
        if (history.isEmpty()) {
            System.out.println("Нечего отменять — история пуста.");
            return;
        }

        ICommand cmd = history.pop();
        try {
            cmd.undo();
            log("Undone: " + cmd.getName());
        } catch (Exception ex) {
            System.out.println("Ошибка при отмене команды " + cmd.getName() + ": " + ex.getMessage());
        }
    }

    // Отменить несколько последних команд
    public void undo(int steps) {
        if (steps <= 0) {
            System.out.println("Шаги должны быть > 0.");
            return;
        }
        for (int i = 0; i < steps; i++) {
            if (history.isEmpty()) {
                System.out.println("История окончена — отменено " + i + " команд(ы).");
                return;
            }
            undoLast();
        }
    }

    private void log(String message) {
        System.out.println("[Invoker Log] " + message);
    }
}
