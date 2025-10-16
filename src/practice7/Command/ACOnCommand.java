package practice7.Command;

public class ACOnCommand implements ICommand {
    private AirConditioner ac;

    public ACOnCommand(AirConditioner ac) {
        this.ac = ac;
    }

    public void execute() {
        ac.on();
        ac.setTemperature(22);
    }

    public void undo() {
        ac.off();
    }
}
