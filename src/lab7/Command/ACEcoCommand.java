package lab7.Command;

public class ACEcoCommand implements ICommand {
    private AirConditioner ac;
    public ACEcoCommand(AirConditioner ac) { this.ac = ac; }
    public void execute() { ac.ecoModeOn(); }
    public void undo() { ac.off(); }
}